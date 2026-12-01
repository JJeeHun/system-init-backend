package com.example.systeminitbackend.presentation.rolemenu

data class CreateRoleMenuRequest(
    val roleId: Long,
    val menuId: Long,
    val canView: Boolean = true,
    val canCreate: Boolean = false,
    val canUpdate: Boolean = false,
    val canDelete: Boolean = false,
)

data class UpdateRoleMenuRequest(
    val canView: Boolean,
    val canCreate: Boolean,
    val canUpdate: Boolean,
    val canDelete: Boolean,
)
