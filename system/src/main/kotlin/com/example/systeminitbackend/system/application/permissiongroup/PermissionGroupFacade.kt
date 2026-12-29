package com.example.systeminitbackend.system.application.permissiongroup

import com.example.systeminitbackend.system.domain.layer0.permissiongroup.PermissionGroupService
import com.example.systeminitbackend.system.domain.layer1.accountpermissiongroup.AccountPermissionGroupService
import com.example.systeminitbackend.system.domain.layer1.permissiongroupmenu.PermissionGroupMenuService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class PermissionGroupFacade(
    private val permissionGroupService: PermissionGroupService,
    private val accountPermissionGroupService: AccountPermissionGroupService,
    private val permissionGroupMenuService: PermissionGroupMenuService,
) {

    @Transactional
    fun delete(id: Long) {
        permissionGroupService.delete(id)
        accountPermissionGroupService.deleteAllByPermissionGroupId(id)
        permissionGroupMenuService.deleteAllByPermissionGroupId(id)
    }
}
