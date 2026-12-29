package com.example.systeminitbackend.system.domain.layer0.menu

import com.example.systeminitbackend.system.domain.common.BaseEntity
import com.example.systeminitbackend.system.domain.common.requireDomain
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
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
class Menu(
    code: String,
    name: String,
    labelKey: String?,
    type: MenuType,
    path: String?,
    icon: String?,
    sortOrder: Int,
    scope: MenuScope,
    enabled: Boolean,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    var parent: Menu? = null
        protected set

    @OneToMany(mappedBy = "parent")
    protected val children: MutableList<Menu> = mutableListOf()

    val parentId: Long?
        get() = parent?.id

    @Column(nullable = false, length = 50, updatable = false)
    var code: String = code
        protected set

    @Column(nullable = false, length = 50)
    var name: String = name
        protected set

    @Column(length = 100)
    var labelKey: String? = labelKey
        protected set

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var type: MenuType = type
        protected set

    @Column(length = 200)
    var path: String? = path
        protected set

    @Column(length = 50)
    var icon: String? = icon
        protected set

    @Column(nullable = false)
    var sortOrder: Int = sortOrder
        protected set

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var scope: MenuScope = scope
        protected set

    @Column(nullable = false)
    var enabled: Boolean = enabled
        protected set

    init {
        requireDomain(code.isNotBlank(), "system.menu.code.required")
        validate(name, sortOrder)
    }

    fun addChild(child: Menu) {
        child.parent = this
        children.add(child)
    }

    fun update(
        parent: Menu?,
        name: String,
        labelKey: String?,
        type: MenuType,
        path: String?,
        icon: String?,
        sortOrder: Int,
        scope: MenuScope,
        enabled: Boolean,
    ) {
        validate(name, sortOrder)
        requireDomain(parent == null || !parent.isSelfOrDescendantOf(this), "system.menu.parent.cycle")
        this.parent?.children?.remove(this)
        this.parent = parent
        parent?.children?.add(this)
        this.name = name
        this.labelKey = labelKey
        this.type = type
        this.path = path
        this.icon = icon
        this.sortOrder = sortOrder
        this.scope = scope
        this.enabled = enabled
    }

    private fun validate(name: String, sortOrder: Int) {
        requireDomain(name.isNotBlank(), "system.menu.name.required")
        requireDomain(sortOrder >= 0, "system.menu.sortOrder.negative")
    }

    override fun delete() {
        requireDomain(children.none { !it.deleted }, "system.menu.delete.hasChildren")
        super.delete()
    }

    protected fun isSelfOrDescendantOf(ancestor: Menu): Boolean {
        var current: Menu? = this
        while (current != null) {
            if (current.id == ancestor.id) return true
            current = current.parent
        }
        return false
    }
}
