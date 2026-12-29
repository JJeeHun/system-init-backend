package com.example.systeminitbackend.system.domain.layer0.permissiongroup

import com.example.systeminitbackend.system.domain.common.BaseEntity
import com.example.systeminitbackend.system.domain.common.requireDomain
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.hibernate.annotations.SQLRestriction

@Entity
@SQLRestriction("deleted = false")
class PermissionGroup(
    code: String,
    name: String,
    description: String?,
    enabled: Boolean,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false, length = 50, updatable = false)
    var code: String = code
        protected set

    @Column(nullable = false, length = 50)
    var name: String = name
        protected set

    @Column(length = 255)
    var description: String? = description
        protected set

    @Column(nullable = false)
    var enabled: Boolean = enabled
        protected set

    init {
        requireDomain(code.isNotBlank(), "system.permissionGroup.code.required")
        validate(name)
    }

    fun update(name: String, description: String?, enabled: Boolean) {
        validate(name)
        this.name = name
        this.description = description
        this.enabled = enabled
    }

    private fun validate(name: String) {
        requireDomain(name.isNotBlank(), "system.permissionGroup.name.required")
    }
}
