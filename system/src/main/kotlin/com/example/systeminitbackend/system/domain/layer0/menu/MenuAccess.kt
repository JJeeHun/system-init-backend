package com.example.systeminitbackend.system.domain.layer0.menu

import jakarta.persistence.Column
import jakarta.persistence.Embeddable

@Embeddable
class MenuAccess(
    @Column(nullable = false)
    val canView: Boolean,

    @Column(nullable = false)
    val canCreate: Boolean,

    @Column(nullable = false)
    val canUpdate: Boolean,

    @Column(nullable = false)
    val canDelete: Boolean,
) {

    fun allows(action: MenuAction): Boolean =
        when (action) {
            MenuAction.VIEW -> canView
            MenuAction.CREATE -> canCreate
            MenuAction.UPDATE -> canUpdate
            MenuAction.DELETE -> canDelete
        }

    fun union(other: MenuAccess): MenuAccess =
        MenuAccess(
            canView = canView || other.canView,
            canCreate = canCreate || other.canCreate,
            canUpdate = canUpdate || other.canUpdate,
            canDelete = canDelete || other.canDelete,
        )
}
