package com.example.systeminitbackend.system.domain.layer1

import com.example.systeminitbackend.system.createFixture
import com.example.systeminitbackend.system.domain.common.DomainException
import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import com.example.systeminitbackend.system.domain.layer0.menu.MenuAccess
import com.example.systeminitbackend.system.domain.layer0.menu.MenuService
import com.example.systeminitbackend.system.domain.layer0.permission.PermissionService
import com.example.systeminitbackend.system.domain.layer0.permissiongroup.PermissionGroupService
import com.example.systeminitbackend.system.domain.layer1.accountmenu.AccountMenuService
import com.example.systeminitbackend.system.domain.layer1.accountpermissiongroup.AccountPermissionGroupService
import com.example.systeminitbackend.system.domain.layer1.menupermission.MenuPermissionService
import com.example.systeminitbackend.system.domain.layer1.permissiongroupmenu.PermissionGroupMenuService
import com.example.systeminitbackend.system.registerFixture
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Timeout
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertFailsWith
import kotlin.test.assertNotEquals

@SpringBootTest
@Timeout(1)
class MappingServiceTest @Autowired constructor(
    private val accountService: AccountService,
    private val permissionService: PermissionService,
    private val permissionGroupService: PermissionGroupService,
    private val menuService: MenuService,
    private val accountMenuService: AccountMenuService,
    private val accountPermissionGroupService: AccountPermissionGroupService,
    private val menuPermissionService: MenuPermissionService,
    private val permissionGroupMenuService: PermissionGroupMenuService,
) {

    @Test
    fun `사용자-권한그룹은 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val accountId = accountService.registerFixture().id!!
        val permissionGroupId = permissionGroupService.createFixture().id!!
        val mapping = accountPermissionGroupService.create(accountId, permissionGroupId)

        assertFailsWith<DomainException> { accountPermissionGroupService.create(accountId, permissionGroupId) }

        accountPermissionGroupService.delete(mapping.id!!)
        assertNotEquals(mapping.id, accountPermissionGroupService.create(accountId, permissionGroupId).id)
    }

    @Test
    fun `사용자-메뉴는 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val accountId = accountService.registerFixture().id!!
        val menuId = menuService.createFixture().id!!
        val mapping = accountMenuService.create(accountId, menuId, MenuAccess(true, true, true, true))

        assertFailsWith<DomainException> {
            accountMenuService.create(accountId, menuId, MenuAccess(true, true, true, true))
        }

        accountMenuService.delete(mapping.id!!)
        assertNotEquals(
            mapping.id,
            accountMenuService.create(accountId, menuId, MenuAccess(true, true, true, true)).id,
        )
    }

    @Test
    fun `메뉴-권한은 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val menuId = menuService.createFixture().id!!
        val permissionId = permissionService.createFixture().id!!
        val mapping = menuPermissionService.create(menuId, permissionId)

        assertFailsWith<DomainException> { menuPermissionService.create(menuId, permissionId) }

        menuPermissionService.delete(mapping.id!!)
        assertNotEquals(mapping.id, menuPermissionService.create(menuId, permissionId).id)
    }

    @Test
    fun `권한그룹-메뉴는 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val permissionGroupId = permissionGroupService.createFixture().id!!
        val menuId = menuService.createFixture().id!!
        val mapping = permissionGroupMenuService.create(permissionGroupId, menuId, MenuAccess(true, false, false, false))

        assertFailsWith<DomainException> {
            permissionGroupMenuService.create(permissionGroupId, menuId, MenuAccess(true, false, false, false))
        }

        permissionGroupMenuService.delete(mapping.id!!)
        assertNotEquals(
            mapping.id,
            permissionGroupMenuService.create(permissionGroupId, menuId, MenuAccess(true, false, false, false)).id,
        )
    }
}
