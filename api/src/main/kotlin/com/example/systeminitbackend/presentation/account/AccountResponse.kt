package com.example.systeminitbackend.presentation.account

import com.example.systeminitbackend.system.domain.layer0.account.Account
import com.example.systeminitbackend.system.domain.layer0.account.Role

data class AccountResponse(
    val id: Long,
    val loginId: String,
    val name: String,
    val email: String,
    val centerCode: String?,
    val role: Role,
    val enabled: Boolean,
) {
    companion object {
        fun from(account: Account): AccountResponse = AccountResponse(
            id = account.id!!,
            loginId = account.loginId,
            name = account.name,
            email = account.email,
            centerCode = account.centerCode,
            role = account.role,
            enabled = account.enabled,
        )
    }
}
