package com.example.systeminitbackend.presentation.role

import com.example.systeminitbackend.system.domain.layer0.role.Role

data class RoleResponse(
    val id: Long,
    val code: String,
    val name: String,
    val description: String?,
    val enabled: Boolean,
) {
    companion object {
        fun from(role: Role): RoleResponse = RoleResponse(
            id = role.id!!,
            code = role.code,
            name = role.name,
            description = role.description,
            enabled = role.enabled,
        )
    }
}
