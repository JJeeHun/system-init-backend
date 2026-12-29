package com.example.systeminitbackend.system.domain.layer1.menupermission

import com.example.systeminitbackend.system.domain.common.requireDomain
import com.example.systeminitbackend.system.domain.layer0.menu.MenuService
import com.example.systeminitbackend.system.domain.layer0.permission.PermissionService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class MenuPermissionService(
    private val menuPermissionRepository: MenuPermissionRepository,
    private val menuService: MenuService,
    private val permissionService: PermissionService,
) {

    @Transactional
    fun create(
        menuId: Long,
        permissionId: Long,
    ): MenuPermission {
        menuService.getById(menuId)
        permissionService.getById(permissionId)
        requireDomain(
            !menuPermissionRepository.existsByMenuIdAndPermissionId(menuId, permissionId),
            "system.menuPermission.duplicate",
            menuId,
            permissionId,
        )
        val menuPermission = MenuPermission(
            menuId = menuId,
            permissionId = permissionId,
        )
        return menuPermissionRepository.save(menuPermission)
    }

    fun getById(id: Long): MenuPermission =
        menuPermissionRepository.findById(id)
            ?: throw NoSuchElementException("system.menuPermission.notFound")

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }

    @Transactional
    fun deleteAllByMenuId(menuId: Long) {
        menuPermissionRepository.findAllByMenuId(menuId).forEach { it.delete() }
    }

    @Transactional
    fun deleteAllByPermissionId(permissionId: Long) {
        menuPermissionRepository.findAllByPermissionId(permissionId).forEach { it.delete() }
    }
}
