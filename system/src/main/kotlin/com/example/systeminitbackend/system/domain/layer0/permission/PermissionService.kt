package com.example.systeminitbackend.system.domain.layer0.permission

import com.example.systeminitbackend.system.domain.common.requireDomain
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class PermissionService(
    private val permissionRepository: PermissionRepository,
) {

    @Transactional
    fun create(
        parentId: Long?,
        name: String,
        pathSegment: String,
        canGet: Boolean,
        canPost: Boolean,
        canPut: Boolean,
        canPatch: Boolean,
        canDelete: Boolean,
        enabled: Boolean,
    ): Permission {
        val permission = Permission(
            name = name,
            pathSegment = pathSegment,
            canGet = canGet,
            canPost = canPost,
            canPut = canPut,
            canPatch = canPatch,
            canDelete = canDelete,
            enabled = enabled,
        )
        val parent = parentId?.let(::getById)
        if (parent == null) validateUniqueRootPathSegment(pathSegment) else parent.addChild(permission)
        return permissionRepository.save(permission)
    }

    fun getById(id: Long): Permission =
        permissionRepository.findById(id) ?: throw NoSuchElementException("system.permission.notFound")

    @Transactional
    fun update(
        id: Long,
        name: String,
        canGet: Boolean,
        canPost: Boolean,
        canPut: Boolean,
        canPatch: Boolean,
        canDelete: Boolean,
        enabled: Boolean,
    ): Permission {
        val permission = getById(id)
        permission.update(
            name = name,
            canGet = canGet,
            canPost = canPost,
            canPut = canPut,
            canPatch = canPatch,
            canDelete = canDelete,
            enabled = enabled,
        )
        return permission
    }

    @Transactional
    fun changePath(id: Long, parentId: Long?, pathSegment: String): Permission {
        val permission = getById(id)
        if (permission.parent?.id == parentId && permission.pathSegment == pathSegment) return permission
        val parent = parentId?.let(::getById)
        if (parent == null) validateUniqueRootPathSegment(pathSegment)
        permission.changePath(parent, pathSegment)
        return permission
    }

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }

    private fun validateUniqueRootPathSegment(pathSegment: String) {
        requireDomain(
            !permissionRepository.existsRootByPathSegment(pathSegment),
            "system.permission.rootPathSegment.duplicate",
            pathSegment,
        )
    }
}
