package com.example.systeminitbackend.system.domain.layer0.permissiongroup

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface PermissionGroupRepository : BaseRepository<PermissionGroup> {
    fun existsByCode(code: String): Boolean
}
