package com.example.systeminitbackend.system.domain.layer0.permission

import jakarta.persistence.Column
import jakarta.persistence.Embeddable

@Embeddable
class AllowedHttpMethods(
    @Column(nullable = false)
    val canGet: Boolean,

    @Column(nullable = false)
    val canPost: Boolean,

    @Column(nullable = false)
    val canPut: Boolean,

    @Column(nullable = false)
    val canPatch: Boolean,

    @Column(nullable = false)
    val canDelete: Boolean,
) {

    fun allows(method: PermissionHttpMethod): Boolean =
        when (method) {
            PermissionHttpMethod.GET -> canGet
            PermissionHttpMethod.POST -> canPost
            PermissionHttpMethod.PUT -> canPut
            PermissionHttpMethod.PATCH -> canPatch
            PermissionHttpMethod.DELETE -> canDelete
        }
}
