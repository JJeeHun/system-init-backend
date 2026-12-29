package com.example.systeminitbackend.system.domain.layer1.accountmenu

import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import com.example.systeminitbackend.system.domain.layer0.menu.MenuService
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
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
        canView: Boolean,
        canCreate: Boolean,
        canUpdate: Boolean,
        canDelete: Boolean,
    ): AccountMenu {
        accountService.getById(accountId)
        menuService.getById(menuId)
        require(!accountMenuRepository.existsByAccountIdAndMenuId(accountId, menuId)) {
            "이미 등록된 계정 메뉴 권한입니다. accountId=$accountId, menuId=$menuId"
        }
        val accountMenu = AccountMenu(
            accountId = accountId,
            menuId = menuId,
            canView = canView,
            canCreate = canCreate,
            canUpdate = canUpdate,
            canDelete = canDelete,
        )
        return accountMenuRepository.save(accountMenu)
    }

    fun getById(id: Long): AccountMenu =
        accountMenuRepository.findById(id)
            ?: throw NoSuchElementException("계정 메뉴 권한을 찾을 수 없습니다. id=$id")

    fun getAll(pageable: Pageable): Slice<AccountMenu> = accountMenuRepository.findAll(pageable)

    fun count(): Long = accountMenuRepository.count()

    @Transactional
    fun changePermissions(
        id: Long,
        canView: Boolean,
        canCreate: Boolean,
        canUpdate: Boolean,
        canDelete: Boolean,
    ): AccountMenu {
        val accountMenu = getById(id)
        accountMenu.changePermissions(canView, canCreate, canUpdate, canDelete)
        return accountMenu
    }

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }
}
