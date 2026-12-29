package com.example.systeminitbackend.system.domain.layer1.permissiongrouppermission

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface PermissionGroupPermissionRepository : BaseRepository<PermissionGroupPermission> {
    fun existsByPermissionGroupIdAndPermissionId(permissionGroupId: Long, permissionId: Long): Boolean
}
