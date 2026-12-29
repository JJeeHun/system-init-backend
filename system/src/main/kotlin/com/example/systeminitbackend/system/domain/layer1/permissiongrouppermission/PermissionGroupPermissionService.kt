package com.example.systeminitbackend.system.domain.layer1.permissiongrouppermission

import com.example.systeminitbackend.system.domain.common.requireDomain
import com.example.systeminitbackend.system.domain.layer0.permission.PermissionService
import com.example.systeminitbackend.system.domain.layer0.permissiongroup.PermissionGroupService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class PermissionGroupPermissionService(
    private val permissionGroupPermissionRepository: PermissionGroupPermissionRepository,
    private val permissionGroupService: PermissionGroupService,
    private val permissionService: PermissionService,
) {

    @Transactional
    fun create(
        permissionGroupId: Long,
        permissionId: Long,
    ): PermissionGroupPermission {
        permissionGroupService.getById(permissionGroupId)
        permissionService.getById(permissionId)
        requireDomain(
            !permissionGroupPermissionRepository.existsByPermissionGroupIdAndPermissionId(permissionGroupId, permissionId),
            "system.permissionGroupPermission.duplicate",
            permissionGroupId,
            permissionId,
        )
        val permissionGroupPermission = PermissionGroupPermission(
            permissionGroupId = permissionGroupId,
            permissionId = permissionId,
        )
        return permissionGroupPermissionRepository.save(permissionGroupPermission)
    }

    fun getById(id: Long): PermissionGroupPermission =
        permissionGroupPermissionRepository.findById(id)
            ?: throw NoSuchElementException("system.permissionGroupPermission.notFound")

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }
}
