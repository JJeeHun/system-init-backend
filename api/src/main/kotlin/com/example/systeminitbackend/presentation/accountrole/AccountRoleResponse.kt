package com.example.systeminitbackend.presentation.accountrole

import com.example.systeminitbackend.system.domain.layer1.accountrole.AccountRole

data class AccountRoleResponse(
    val id: Long,
    val accountId: Long,
    val roleId: Long,
) {
    companion object {
        fun from(accountRole: AccountRole): AccountRoleResponse = AccountRoleResponse(
            id = accountRole.id!!,
            accountId = accountRole.accountId,
            roleId = accountRole.roleId,
        )
    }
}
