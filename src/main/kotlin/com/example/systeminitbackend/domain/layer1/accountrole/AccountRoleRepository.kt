package com.example.systeminitbackend.domain.layer1.accountrole

import com.example.systeminitbackend.domain.common.BaseRepository

interface AccountRoleRepository : BaseRepository<AccountRole> {
    fun existsByAccountIdAndRoleId(accountId: Long, roleId: Long): Boolean
}
