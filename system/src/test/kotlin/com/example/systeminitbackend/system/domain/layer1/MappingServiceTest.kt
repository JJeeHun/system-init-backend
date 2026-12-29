package com.example.systeminitbackend.system.domain.layer1

import com.example.systeminitbackend.system.createFixture
import com.example.systeminitbackend.system.domain.common.DomainException
import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import com.example.systeminitbackend.system.domain.layer0.menu.MenuService
import com.example.systeminitbackend.system.domain.layer0.permission.PermissionService
import com.example.systeminitbackend.system.domain.layer0.permissiongroup.PermissionGroupService
import com.example.systeminitbackend.system.domain.layer1.accountpermission.AccountPermissionService
import com.example.systeminitbackend.system.domain.layer1.accountpermissiongroup.AccountPermissionGroupService
import com.example.systeminitbackend.system.domain.layer1.permissiongroupmenu.PermissionGroupMenuService
import com.example.systeminitbackend.system.domain.layer1.permissiongrouppermission.PermissionGroupPermissionService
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
    private val accountPermissionService: AccountPermissionService,
    private val accountPermissionGroupService: AccountPermissionGroupService,
    private val permissionGroupPermissionService: PermissionGroupPermissionService,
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
    fun `사용자-권한은 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val accountId = accountService.registerFixture().id!!
        val permissionId = permissionService.createFixture().id!!
        val mapping = accountPermissionService.create(accountId, permissionId)

        assertFailsWith<DomainException> { accountPermissionService.create(accountId, permissionId) }

        accountPermissionService.delete(mapping.id!!)
        assertNotEquals(mapping.id, accountPermissionService.create(accountId, permissionId).id)
    }

    @Test
    fun `권한그룹-권한은 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val permissionGroupId = permissionGroupService.createFixture().id!!
        val permissionId = permissionService.createFixture().id!!
        val mapping = permissionGroupPermissionService.create(permissionGroupId, permissionId)

        assertFailsWith<DomainException> { permissionGroupPermissionService.create(permissionGroupId, permissionId) }

        permissionGroupPermissionService.delete(mapping.id!!)
        assertNotEquals(mapping.id, permissionGroupPermissionService.create(permissionGroupId, permissionId).id)
    }

    @Test
    fun `권한그룹-메뉴는 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val permissionGroupId = permissionGroupService.createFixture().id!!
        val menuId = menuService.createFixture().id!!
        val mapping = permissionGroupMenuService.create(permissionGroupId, menuId, true, false, false, false)

        assertFailsWith<DomainException> {
            permissionGroupMenuService.create(permissionGroupId, menuId, true, false, false, false)
        }

        permissionGroupMenuService.delete(mapping.id!!)
        assertNotEquals(
            mapping.id,
            permissionGroupMenuService.create(permissionGroupId, menuId, true, false, false, false).id,
        )
    }
}
