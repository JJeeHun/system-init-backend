package com.example.systeminitbackend.system.domain.layer1.permissiongroupmenu

import com.example.systeminitbackend.system.domain.common.requireDomain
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
        canView: Boolean,
        canCreate: Boolean,
        canUpdate: Boolean,
        canDelete: Boolean,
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
            canView = canView,
            canCreate = canCreate,
            canUpdate = canUpdate,
            canDelete = canDelete,
        )
        return permissionGroupMenuRepository.save(permissionGroupMenu)
    }

    fun getById(id: Long): PermissionGroupMenu =
        permissionGroupMenuRepository.findById(id)
            ?: throw NoSuchElementException("system.permissionGroupMenu.notFound")

    @Transactional
    fun changePermissions(
        id: Long,
        canView: Boolean,
        canCreate: Boolean,
        canUpdate: Boolean,
        canDelete: Boolean,
    ): PermissionGroupMenu {
        val permissionGroupMenu = getById(id)
        permissionGroupMenu.changePermissions(canView, canCreate, canUpdate, canDelete)
        return permissionGroupMenu
    }

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }
}
