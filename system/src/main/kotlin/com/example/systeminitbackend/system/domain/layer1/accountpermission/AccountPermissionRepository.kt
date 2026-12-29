package com.example.systeminitbackend.system.domain.layer1.accountpermission

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface AccountPermissionRepository : BaseRepository<AccountPermission> {
    fun existsByAccountIdAndPermissionId(accountId: Long, permissionId: Long): Boolean
}
