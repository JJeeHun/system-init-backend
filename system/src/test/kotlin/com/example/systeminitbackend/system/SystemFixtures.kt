package com.example.systeminitbackend.system

import com.example.systeminitbackend.system.domain.layer0.account.Account
import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import com.example.systeminitbackend.system.domain.layer0.account.Role
import com.example.systeminitbackend.system.domain.layer0.commoncode.CommonCode
import com.example.systeminitbackend.system.domain.layer0.commoncode.CommonCodeGroup
import com.example.systeminitbackend.system.domain.layer0.commoncode.CommonCodeService
import com.example.systeminitbackend.system.domain.layer0.menu.Menu
import com.example.systeminitbackend.system.domain.layer0.menu.MenuScope
import com.example.systeminitbackend.system.domain.layer0.menu.MenuService
import com.example.systeminitbackend.system.domain.layer0.menu.MenuType
import com.example.systeminitbackend.system.domain.layer0.permission.AllowedHttpMethods
import com.example.systeminitbackend.system.domain.layer0.permission.Permission
import com.example.systeminitbackend.system.domain.layer0.permission.PermissionService
import com.example.systeminitbackend.system.domain.layer0.permissiongroup.PermissionGroup
import com.example.systeminitbackend.system.domain.layer0.permissiongroup.PermissionGroupService
import java.util.UUID

fun uniqueValue(prefix: String): String = "$prefix-${UUID.randomUUID().toString().take(8)}"

fun AccountService.registerFixture(
    loginId: String = uniqueValue("login"),
    role: Role? = null,
): Account = register(loginId, "password", "name", "${uniqueValue("mail")}@test.com", null, role, true)

fun CommonCodeService.createGroupFixture(code: String = uniqueValue("group")): CommonCodeGroup =
    createGroup(code, "name", null, 0, true)

fun CommonCodeService.createCodeFixture(groupId: Long, code: String = uniqueValue("code")): CommonCode =
    createCode(groupId, code, "name", null, 0, true)

fun MenuService.createFixture(code: String = uniqueValue("menu")): Menu =
    create(null, code, "name", null, MenuType.PAGE, null, null, 0, MenuScope.GENERAL, true)

fun PermissionService.createFixture(parentId: Long? = null, pathSegment: String = uniqueValue("path")): Permission =
    create(parentId, "name", pathSegment, AllowedHttpMethods(true, false, false, false, false), true)

fun PermissionGroupService.createFixture(code: String = uniqueValue("group")): PermissionGroup =
    create(code, "name", null, true)
