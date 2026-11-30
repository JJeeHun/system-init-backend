package com.example.systeminitbackend.presentation.accountmenu

data class CreateAccountMenuRequest(
    val accountId: Long,
    val menuId: Long,
    val canView: Boolean = true,
    val canCreate: Boolean = false,
    val canUpdate: Boolean = false,
    val canDelete: Boolean = false,
)

data class UpdateAccountMenuRequest(
    val canView: Boolean,
    val canCreate: Boolean,
    val canUpdate: Boolean,
    val canDelete: Boolean,
)
