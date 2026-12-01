package com.example.systeminitbackend.domain.layer1.accountmenu

import com.example.systeminitbackend.domain.common.BaseRepository

interface AccountMenuRepository : BaseRepository<AccountMenu> {
    fun existsByAccountIdAndMenuId(accountId: Long, menuId: Long): Boolean
}
