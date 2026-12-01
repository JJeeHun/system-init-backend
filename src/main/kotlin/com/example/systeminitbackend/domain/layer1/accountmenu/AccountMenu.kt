package com.example.systeminitbackend.domain.layer1.accountmenu

import com.example.systeminitbackend.domain.common.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint
import org.hibernate.annotations.SQLRestriction

@Entity
@SQLRestriction("deleted = false")
@Table(uniqueConstraints = [UniqueConstraint(columnNames = ["account_id", "menu_id"])])
class AccountMenu(
    accountId: Long,
    menuId: Long,
    canView: Boolean,
    canCreate: Boolean,
    canUpdate: Boolean,
    canDelete: Boolean,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false, updatable = false)
    var accountId: Long = accountId
        protected set

    @Column(nullable = false, updatable = false)
    var menuId: Long = menuId
        protected set

    @Column(nullable = false)
    var canView: Boolean = canView
        protected set

    @Column(nullable = false)
    var canCreate: Boolean = canCreate
        protected set

    @Column(nullable = false)
    var canUpdate: Boolean = canUpdate
        protected set

    @Column(nullable = false)
    var canDelete: Boolean = canDelete
        protected set

    fun changePermissions(canView: Boolean, canCreate: Boolean, canUpdate: Boolean, canDelete: Boolean) {
        this.canView = canView
        this.canCreate = canCreate
        this.canUpdate = canUpdate
        this.canDelete = canDelete
    }
}
