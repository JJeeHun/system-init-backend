package com.example.systeminitbackend.presentation.menu

import com.example.systeminitbackend.system.domain.layer0.menu.Menu
import com.example.systeminitbackend.system.domain.layer0.menu.MenuScope
import com.example.systeminitbackend.system.domain.layer0.menu.MenuType

data class MenuResponse(
    val id: Long,
    val parentId: Long?,
    val code: String,
    val name: String,
    val labelKey: String?,
    val type: MenuType,
    val path: String?,
    val icon: String?,
    val sortOrder: Int,
    val scope: MenuScope,
    val enabled: Boolean,
) {
    companion object {
        fun from(menu: Menu): MenuResponse = MenuResponse(
            id = menu.id!!,
            parentId = menu.parentId,
            code = menu.code,
            name = menu.name,
            labelKey = menu.labelKey,
            type = menu.type,
            path = menu.path,
            icon = menu.icon,
            sortOrder = menu.sortOrder,
            scope = menu.scope,
            enabled = menu.enabled,
        )
    }
}
