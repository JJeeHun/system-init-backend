package com.example.systeminitbackend.system.domain.layer0.commoncode

import com.example.systeminitbackend.system.domain.common.BaseEntity
import com.example.systeminitbackend.system.domain.common.requireDomain
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import org.hibernate.annotations.SQLRestriction

@Entity
@SQLRestriction("deleted = false")
class CommonCodeGroup(
    code: String,
    name: String,
    description: String?,
    sortOrder: Int,
    enabled: Boolean,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false, length = 50, updatable = false)
    var code: String = code
        protected set

    @OneToMany(mappedBy = "group", cascade = [CascadeType.PERSIST])
    protected val codes: MutableList<CommonCode> = mutableListOf()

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
        requireDomain(code.isNotBlank(), "system.commonCodeGroup.code.required")
        validate(name, sortOrder)
    }

    fun addCode(code: String, name: String, description: String?, sortOrder: Int, enabled: Boolean): CommonCode {
        requireDomain(
            codes.none { !it.deleted && it.code == code },
            "system.commonCode.code.duplicate",
            id!!,
            code,
        )
        val commonCode = CommonCode(
            group = this,
            code = code,
            name = name,
            description = description,
            sortOrder = sortOrder,
            enabled = enabled,
        )
        codes.add(commonCode)
        return commonCode
    }

    fun update(name: String, description: String?, sortOrder: Int, enabled: Boolean) {
        validate(name, sortOrder)
        this.name = name
        this.description = description
        this.sortOrder = sortOrder
        this.enabled = enabled
    }

    override fun delete() {
        codes.filter { !it.deleted }.forEach { it.delete() }
        super.delete()
    }

    private fun validate(name: String, sortOrder: Int) {
        requireDomain(name.isNotBlank(), "system.commonCodeGroup.name.required")
        requireDomain(sortOrder >= 0, "system.commonCodeGroup.sortOrder.negative")
    }
}
