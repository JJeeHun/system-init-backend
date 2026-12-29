package com.example.systeminitbackend.system.domain.layer1.permissiongroupmenu

import com.example.systeminitbackend.system.domain.common.BaseEntity
import com.example.systeminitbackend.system.domain.layer0.menu.MenuAccess
import jakarta.persistence.Column
import jakarta.persistence.Embedded
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.hibernate.annotations.SQLRestriction

@Entity
@SQLRestriction("deleted = false")
class PermissionGroupMenu(
    permissionGroupId: Long,
    menuId: Long,
    access: MenuAccess,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false, updatable = false)
    var permissionGroupId: Long = permissionGroupId
        protected set

    @Column(nullable = false, updatable = false)
    var menuId: Long = menuId
        protected set

    @Embedded
    var access: MenuAccess = access
        protected set

    fun changeAccess(access: MenuAccess) {
        this.access = access
    }
}
