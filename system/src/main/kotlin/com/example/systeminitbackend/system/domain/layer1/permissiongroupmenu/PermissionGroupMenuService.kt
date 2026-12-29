package com.example.systeminitbackend.system.domain.layer1.permissiongroupmenu

import com.example.systeminitbackend.system.domain.common.requireDomain
import com.example.systeminitbackend.system.domain.layer0.menu.MenuAccess
import com.example.systeminitbackend.system.domain.layer0.menu.MenuService
import com.example.systeminitbackend.system.domain.layer0.permissiongroup.PermissionGroupService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class PermissionGroupMenuService(
    private val permissionGroupMenuRepository: PermissionGroupMenuRepository,
    private val permissionGroupService: PermissionGroupService,
    private val menuService: MenuService,
) {

    @Transactional
    fun create(
        permissionGroupId: Long,
        menuId: Long,
        access: MenuAccess,
    ): PermissionGroupMenu {
        permissionGroupService.getById(permissionGroupId)
        menuService.getById(menuId)
        requireDomain(
            !permissionGroupMenuRepository.existsByPermissionGroupIdAndMenuId(permissionGroupId, menuId),
            "system.permissionGroupMenu.duplicate",
            permissionGroupId,
            menuId,
        )
        val permissionGroupMenu = PermissionGroupMenu(
            permissionGroupId = permissionGroupId,
            menuId = menuId,
            access = access,
        )
        return permissionGroupMenuRepository.save(permissionGroupMenu)
    }

    fun getById(id: Long): PermissionGroupMenu =
        permissionGroupMenuRepository.findById(id)
            ?: throw NoSuchElementException("system.permissionGroupMenu.notFound")

    @Transactional
    fun changeAccess(id: Long, access: MenuAccess): PermissionGroupMenu {
        val permissionGroupMenu = getById(id)
        permissionGroupMenu.changeAccess(access)
        return permissionGroupMenu
    }

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }

    @Transactional
    fun deleteAllByMenuId(menuId: Long) {
        permissionGroupMenuRepository.findAllByMenuId(menuId).forEach { it.delete() }
    }

    @Transactional
    fun deleteAllByPermissionGroupId(permissionGroupId: Long) {
        permissionGroupMenuRepository.findAllByPermissionGroupId(permissionGroupId).forEach { it.delete() }
    }
}
