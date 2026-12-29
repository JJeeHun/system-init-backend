package com.example.systeminitbackend.system.domain.layer1.menupermission

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface MenuPermissionRepository : BaseRepository<MenuPermission> {
    fun existsByMenuIdAndPermissionId(menuId: Long, permissionId: Long): Boolean

    fun findAllByMenuId(menuId: Long): List<MenuPermission>

    fun findAllByPermissionId(permissionId: Long): List<MenuPermission>
}
