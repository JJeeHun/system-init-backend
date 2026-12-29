package com.example.systeminitbackend.system.domain.layer0.account

import com.example.systeminitbackend.system.domain.common.BaseEntity
import com.example.systeminitbackend.system.domain.common.requireDomain
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.hibernate.annotations.SQLRestriction

@Entity
@SQLRestriction("deleted = false")
class Account private constructor(
    loginId: String,
    password: String,
    name: String,
    email: String,
    centerCode: String?,
    role: Role,
    enabled: Boolean,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false, unique = true, length = 50, updatable = false)
    var loginId: String = loginId
        protected set

    @Column(nullable = false, length = 255)
    var password: String = password
        protected set

    @Column(nullable = false, length = 50)
    var name: String = name
        protected set

    @Column(nullable = false, unique = true, length = 100)
    var email: String = email
        protected set

    @Column(length = 50)
    var centerCode: String? = centerCode
        protected set

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var role: Role = role
        protected set

    @Column(nullable = false)
    var enabled: Boolean = enabled
        protected set

    init {
        requireDomain(loginId.isNotBlank(), "system.account.loginId.required")
        validateProfile(name, email, centerCode)
    }

    companion object {
        fun register(
            loginId: String,
            rawPassword: String,
            name: String,
            email: String,
            centerCode: String?,
            role: Role?,
            enabled: Boolean,
            passwordEncoder: PasswordEncoder,
        ): Account {
            validateRawPassword(rawPassword)
            return Account(
                loginId,
                passwordEncoder.encode(rawPassword),
                name,
                email,
                centerCode,
                role ?: Role.USER,
                enabled,
            )
        }

        private fun validateRawPassword(rawPassword: String) {
            requireDomain(rawPassword.isNotBlank(), "system.account.password.required")
        }

        private fun validateProfile(name: String, email: String, centerCode: String?) {
            requireDomain(name.isNotBlank(), "system.account.name.required")
            requireDomain(email.isNotBlank(), "system.account.email.required")
            requireDomain(centerCode == null || centerCode.isNotBlank(), "system.account.centerCode.blank")
        }
    }

    fun updateProfile(name: String, email: String, centerCode: String?) {
        validateProfile(name, email, centerCode)
        this.name = name
        this.email = email
        this.centerCode = centerCode
    }

    fun changePassword(rawPassword: String, passwordEncoder: PasswordEncoder) {
        validateRawPassword(rawPassword)
        this.password = passwordEncoder.encode(rawPassword)
    }

    fun matchesPassword(rawPassword: String, passwordEncoder: PasswordEncoder): Boolean =
        passwordEncoder.matches(rawPassword, this.password)

    fun changeRole(role: Role) {
        this.role = role
    }

    fun enable() {
        this.enabled = true
    }

    fun disable() {
        this.enabled = false
    }
}
