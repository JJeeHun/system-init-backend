package com.example.systeminitbackend.system.application.permission

import com.example.systeminitbackend.system.domain.layer0.permission.PermissionService
import com.example.systeminitbackend.system.domain.layer1.menupermission.MenuPermissionService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class PermissionFacade(
    private val permissionService: PermissionService,
    private val menuPermissionService: MenuPermissionService,
) {

    @Transactional
    fun delete(id: Long) {
        permissionService.delete(id)
        menuPermissionService.deleteAllByPermissionId(id)
    }
}
