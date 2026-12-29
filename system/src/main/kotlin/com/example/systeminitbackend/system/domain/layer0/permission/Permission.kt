package com.example.systeminitbackend.system.domain.layer0.permission

import com.example.systeminitbackend.system.domain.common.BaseEntity
import com.example.systeminitbackend.system.domain.common.requireDomain
import jakarta.persistence.Column
import jakarta.persistence.Embedded
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import org.hibernate.annotations.SQLRestriction

@Entity
@SQLRestriction("deleted = false")
class Permission(
    name: String,
    pathSegment: String,
    allowedHttpMethods: AllowedHttpMethods,
    enabled: Boolean,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    var parent: Permission? = null
        protected set

    @OneToMany(mappedBy = "parent")
    protected val children: MutableList<Permission> = mutableListOf()

    @Column(nullable = false, length = 50)
    var name: String = name
        protected set

    @Column(nullable = false, length = 100)
    var pathSegment: String = pathSegment
        protected set

    @Embedded
    var allowedHttpMethods: AllowedHttpMethods = allowedHttpMethods
        protected set

    @Column(nullable = false)
    var enabled: Boolean = enabled
        protected set

    val fullPath: String
        get() = "${parent?.fullPath.orEmpty()}/$pathSegment"

    init {
        validatePathSegment(pathSegment)
        validate(name)
    }

    fun addChild(child: Permission) {
        validateUniqueChildPathSegment(child.pathSegment, child)
        child.parent = this
        children.add(child)
    }

    fun update(
        name: String,
        allowedHttpMethods: AllowedHttpMethods,
        enabled: Boolean,
    ) {
        validate(name)
        this.name = name
        this.allowedHttpMethods = allowedHttpMethods
        this.enabled = enabled
    }

    fun changePath(parent: Permission?, pathSegment: String) {
        validatePathSegment(pathSegment)
        requireDomain(parent == null || !parent.isSelfOrDescendantOf(this), "system.permission.parent.cycle")
        parent?.validateUniqueChildPathSegment(pathSegment, this)
        this.parent?.children?.remove(this)
        this.parent = parent
        parent?.children?.add(this)
        this.pathSegment = pathSegment
    }

    override fun delete() {
        requireDomain(children.none { !it.deleted }, "system.permission.delete.hasChildren")
        super.delete()
    }

    protected fun validateUniqueChildPathSegment(pathSegment: String, target: Permission) {
        requireDomain(
            children.none { !it.deleted && it.id != target.id && it.pathSegment == pathSegment },
            "system.permission.pathSegment.duplicate",
            pathSegment,
        )
    }

    protected fun isSelfOrDescendantOf(ancestor: Permission): Boolean {
        var current: Permission? = this
        while (current != null) {
            if (current.id == ancestor.id) return true
            current = current.parent
        }
        return false
    }

    private fun validatePathSegment(pathSegment: String) {
        requireDomain(pathSegment.isNotBlank(), "system.permission.pathSegment.required")
        requireDomain(!pathSegment.contains('/'), "system.permission.pathSegment.slash")
    }

    private fun validate(name: String) {
        requireDomain(name.isNotBlank(), "system.permission.name.required")
    }
}
