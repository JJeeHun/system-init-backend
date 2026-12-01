package com.example.systeminitbackend.domain.layer1.accountrole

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
@Table(uniqueConstraints = [UniqueConstraint(columnNames = ["account_id", "role_id"])])
class AccountRole(
    accountId: Long,
    roleId: Long,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false, updatable = false)
    var accountId: Long = accountId
        protected set

    @Column(nullable = false, updatable = false)
    var roleId: Long = roleId
        protected set
}
