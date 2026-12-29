package com.example.systeminitbackend.system.domain.layer0.commoncode

import com.example.systeminitbackend.system.domain.common.BaseEntity
import com.example.systeminitbackend.system.domain.common.requireDomain
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import org.hibernate.annotations.SQLRestriction

@Entity
@SQLRestriction("deleted = false")
class CommonCode internal constructor(
    group: CommonCodeGroup,
    code: String,
    name: String,
    description: String?,
    sortOrder: Int,
    enabled: Boolean,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false, updatable = false)
    val group: CommonCodeGroup = group

    val groupId: Long
        get() = group.id!!

    @Column(nullable = false, length = 50, updatable = false)
    var code: String = code
        protected set

    @Column(nullable = false, length = 50)
    var name: String = name
        protected set

    @Column(length = 255)
    var description: String? = description
        protected set

    @Column(nullable = false)
    var sortOrder: Int = sortOrder
        protected set

    @Column(nullable = false)
    var enabled: Boolean = enabled
        protected set

    init {
        requireDomain(code.isNotBlank(), "system.commonCode.code.required")
        validate(name, sortOrder)
    }

    fun update(name: String, description: String?, sortOrder: Int, enabled: Boolean) {
        validate(name, sortOrder)
        this.name = name
        this.description = description
        this.sortOrder = sortOrder
        this.enabled = enabled
    }

    private fun validate(name: String, sortOrder: Int) {
        requireDomain(name.isNotBlank(), "system.commonCode.name.required")
        requireDomain(sortOrder >= 0, "system.commonCode.sortOrder.negative")
    }
}
