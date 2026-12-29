package com.example.systeminitbackend.system.domain.layer1.accountpermission

import com.example.systeminitbackend.system.domain.common.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.hibernate.annotations.SQLRestriction

@Entity
@SQLRestriction("deleted = false")
class AccountPermission(
    accountId: Long,
    permissionId: Long,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false, updatable = false)
    var accountId: Long = accountId
        protected set

    @Column(nullable = false, updatable = false)
    var permissionId: Long = permissionId
        protected set
}
