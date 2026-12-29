package com.example.systeminitbackend.system.application.menu

import com.example.systeminitbackend.system.domain.layer0.menu.MenuService
import com.example.systeminitbackend.system.domain.layer1.accountmenu.AccountMenuService
import com.example.systeminitbackend.system.domain.layer1.menupermission.MenuPermissionService
import com.example.systeminitbackend.system.domain.layer1.permissiongroupmenu.PermissionGroupMenuService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class MenuFacade(
    private val menuService: MenuService,
    private val permissionGroupMenuService: PermissionGroupMenuService,
    private val accountMenuService: AccountMenuService,
    private val menuPermissionService: MenuPermissionService,
) {

    @Transactional
    fun delete(id: Long) {
        menuService.delete(id)
        permissionGroupMenuService.deleteAllByMenuId(id)
        accountMenuService.deleteAllByMenuId(id)
        menuPermissionService.deleteAllByMenuId(id)
    }
}
