package com.example.systeminitbackend.presentation.accountmenu

import com.example.systeminitbackend.system.domain.layer1.accountmenu.AccountMenu

data class AccountMenuResponse(
    val id: Long,
    val accountId: Long,
    val menuId: Long,
    val canView: Boolean,
    val canCreate: Boolean,
    val canUpdate: Boolean,
    val canDelete: Boolean,
) {
    companion object {
        fun from(accountMenu: AccountMenu): AccountMenuResponse = AccountMenuResponse(
            id = accountMenu.id!!,
            accountId = accountMenu.accountId,
            menuId = accountMenu.menuId,
            canView = accountMenu.canView,
            canCreate = accountMenu.canCreate,
            canUpdate = accountMenu.canUpdate,
            canDelete = accountMenu.canDelete,
        )
    }
}
