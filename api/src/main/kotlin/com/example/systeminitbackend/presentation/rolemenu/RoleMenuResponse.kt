package com.example.systeminitbackend.presentation.rolemenu

import com.example.systeminitbackend.system.domain.layer1.rolemenu.RoleMenu

data class RoleMenuResponse(
    val id: Long,
    val roleId: Long,
    val menuId: Long,
    val canView: Boolean,
    val canCreate: Boolean,
    val canUpdate: Boolean,
    val canDelete: Boolean,
) {
    companion object {
        fun from(roleMenu: RoleMenu): RoleMenuResponse = RoleMenuResponse(
            id = roleMenu.id!!,
            roleId = roleMenu.roleId,
            menuId = roleMenu.menuId,
            canView = roleMenu.canView,
            canCreate = roleMenu.canCreate,
            canUpdate = roleMenu.canUpdate,
            canDelete = roleMenu.canDelete,
        )
    }
}
