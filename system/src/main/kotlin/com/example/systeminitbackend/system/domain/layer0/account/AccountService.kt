package com.example.systeminitbackend.system.domain.layer0.account

import com.example.systeminitbackend.system.domain.common.requireDomain
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class AccountService(
    private val accountRepository: AccountRepository,
    private val passwordEncoder: PasswordEncoder,
) {

    @Transactional
    fun register(
        loginId: String,
        rawPassword: String,
        name: String,
        email: String,
        centerCode: String?,
        role: Role?,
        enabled: Boolean,
    ): Account {
        requireDomain(
            !accountRepository.existsLoginIdIncludingDeleted(loginId),
            "system.account.loginId.duplicate",
            loginId,
        )
        validateUniqueEmail(email, null)
        val account = Account.register(
            loginId = loginId,
            rawPassword = rawPassword,
            name = name,
            email = email,
            centerCode = centerCode,
            role = role,
            enabled = enabled,
            passwordEncoder = passwordEncoder,
        )
        return accountRepository.save(account)
    }

    fun getById(id: Long): Account =
        accountRepository.findById(id) ?: throw NoSuchElementException("system.account.notFound")

    @Transactional
    fun updateProfile(id: Long, name: String, email: String, centerCode: String?): Account {
        val account = getById(id)
        validateUniqueEmail(email, id)
        account.updateProfile(name, email, centerCode)
        return account
    }

    @Transactional
    fun changeRole(id: Long, role: Role): Account {
        val account = getById(id)
        account.changeRole(role)
        return account
    }

    @Transactional
    internal fun delete(id: Long) {
        getById(id).delete()
    }

    private fun validateUniqueEmail(email: String, excludedId: Long?) {
        requireDomain(
            !accountRepository.existsEmailIncludingDeleted(email, excludedId),
            "system.account.email.duplicate",
            email,
        )
    }
}
