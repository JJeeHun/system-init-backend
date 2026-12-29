package com.example.systeminitbackend.system.domain.layer1.accountrole

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface AccountRoleRepository : BaseRepository<AccountRole> {
    fun existsByAccountIdAndRoleId(accountId: Long, roleId: Long): Boolean
}
