package com.example.systeminitbackend.system.domain.layer1.accountpermissiongroup

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface AccountPermissionGroupRepository : BaseRepository<AccountPermissionGroup> {
    fun existsByAccountIdAndPermissionGroupId(accountId: Long, permissionGroupId: Long): Boolean

    fun findAllByAccountId(accountId: Long): List<AccountPermissionGroup>

    fun findAllByPermissionGroupId(permissionGroupId: Long): List<AccountPermissionGroup>
}
