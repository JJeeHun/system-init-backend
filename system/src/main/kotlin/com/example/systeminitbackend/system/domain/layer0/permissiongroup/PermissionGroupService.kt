package com.example.systeminitbackend.system.domain.layer0.permissiongroup

import com.example.systeminitbackend.system.domain.common.requireDomain
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class PermissionGroupService(
    private val permissionGroupRepository: PermissionGroupRepository,
) {

    @Transactional
    fun create(
        code: String,
        name: String,
        description: String?,
        enabled: Boolean,
    ): PermissionGroup {
        requireDomain(!permissionGroupRepository.existsByCode(code), "system.permissionGroup.code.duplicate", code)
        val permissionGroup = PermissionGroup(
            code = code,
            name = name,
            description = description,
            enabled = enabled,
        )
        return permissionGroupRepository.save(permissionGroup)
    }

    fun getById(id: Long): PermissionGroup =
        permissionGroupRepository.findById(id) ?: throw NoSuchElementException("system.permissionGroup.notFound")

    @Transactional
    fun update(
        id: Long,
        name: String,
        description: String?,
        enabled: Boolean,
    ): PermissionGroup {
        val permissionGroup = getById(id)
        permissionGroup.update(
            name = name,
            description = description,
            enabled = enabled,
        )
        return permissionGroup
    }

    @Transactional
    internal fun delete(id: Long) {
        getById(id).delete()
    }
}
