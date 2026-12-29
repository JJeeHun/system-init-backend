package com.example.systeminitbackend.system.domain.layer1.permissiongroupmenu

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface PermissionGroupMenuRepository : BaseRepository<PermissionGroupMenu> {
    fun existsByPermissionGroupIdAndMenuId(permissionGroupId: Long, menuId: Long): Boolean
}
