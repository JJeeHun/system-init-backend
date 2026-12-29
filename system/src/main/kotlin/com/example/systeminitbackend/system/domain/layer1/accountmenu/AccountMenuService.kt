package com.example.systeminitbackend.system.domain.layer1.accountmenu

import com.example.systeminitbackend.system.domain.common.requireDomain
import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import com.example.systeminitbackend.system.domain.layer0.menu.MenuAccess
import com.example.systeminitbackend.system.domain.layer0.menu.MenuService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class AccountMenuService(
    private val accountMenuRepository: AccountMenuRepository,
    private val accountService: AccountService,
    private val menuService: MenuService,
) {

    @Transactional
    fun create(
        accountId: Long,
        menuId: Long,
        access: MenuAccess,
    ): AccountMenu {
        accountService.getById(accountId)
        menuService.getById(menuId)
        requireDomain(
            !accountMenuRepository.existsByAccountIdAndMenuId(accountId, menuId),
            "system.accountMenu.duplicate",
            accountId,
            menuId,
        )
        val accountMenu = AccountMenu(
            accountId = accountId,
            menuId = menuId,
            access = access,
        )
        return accountMenuRepository.save(accountMenu)
    }

    fun getById(id: Long): AccountMenu =
        accountMenuRepository.findById(id)
            ?: throw NoSuchElementException("system.accountMenu.notFound")

    @Transactional
    fun changeAccess(id: Long, access: MenuAccess): AccountMenu {
        val accountMenu = getById(id)
        accountMenu.changeAccess(access)
        return accountMenu
    }

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }

    @Transactional
    fun deleteAllByMenuId(menuId: Long) {
        accountMenuRepository.findAllByMenuId(menuId).forEach { it.delete() }
    }

    @Transactional
    fun deleteAllByAccountId(accountId: Long) {
        accountMenuRepository.findAllByAccountId(accountId).forEach { it.delete() }
    }
}
