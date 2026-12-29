package com.example.systeminitbackend.system.domain.layer1.accountmenu

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface AccountMenuRepository : BaseRepository<AccountMenu> {
    fun existsByAccountIdAndMenuId(accountId: Long, menuId: Long): Boolean

    fun findAllByMenuId(menuId: Long): List<AccountMenu>

    fun findAllByAccountId(accountId: Long): List<AccountMenu>
}
