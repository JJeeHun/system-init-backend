package com.example.systeminitbackend.system.domain.layer1.rolemenu

import com.example.systeminitbackend.system.domain.layer0.menu.MenuService
import com.example.systeminitbackend.system.domain.layer0.role.RoleService
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class RoleMenuService(
    private val roleMenuRepository: RoleMenuRepository,
    private val roleService: RoleService,
    private val menuService: MenuService,
) {

    @Transactional
    fun create(
        roleId: Long,
        menuId: Long,
        canView: Boolean,
        canCreate: Boolean,
        canUpdate: Boolean,
        canDelete: Boolean,
    ): RoleMenu {
        roleService.getById(roleId)
        menuService.getById(menuId)
        require(!roleMenuRepository.existsByRoleIdAndMenuId(roleId, menuId)) {
            "이미 등록된 역할 메뉴 권한입니다. roleId=$roleId, menuId=$menuId"
        }
        val roleMenu = RoleMenu(
            roleId = roleId,
            menuId = menuId,
            canView = canView,
            canCreate = canCreate,
            canUpdate = canUpdate,
            canDelete = canDelete,
        )
        return roleMenuRepository.save(roleMenu)
    }

    fun getById(id: Long): RoleMenu =
        roleMenuRepository.findById(id)
            ?: throw NoSuchElementException("역할 메뉴 권한을 찾을 수 없습니다. id=$id")

    fun getAll(pageable: Pageable): Slice<RoleMenu> = roleMenuRepository.findAll(pageable)

    fun count(): Long = roleMenuRepository.count()

    @Transactional
    fun changePermissions(
        id: Long,
        canView: Boolean,
        canCreate: Boolean,
        canUpdate: Boolean,
        canDelete: Boolean,
    ): RoleMenu {
        val roleMenu = getById(id)
        roleMenu.changePermissions(canView, canCreate, canUpdate, canDelete)
        return roleMenu
    }

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }
}
