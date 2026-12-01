package com.example.systeminitbackend.domain.layer0.menu

import com.example.systeminitbackend.domain.common.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.hibernate.annotations.SQLRestriction

@Entity
@SQLRestriction("deleted = false")
class Menu(
    parentId: Long?,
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

    var parentId: Long? = parentId
        protected set

    @Column(nullable = false, unique = true, length = 50, updatable = false)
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
        require(code.isNotBlank()) { "메뉴 코드는 필수입니다." }
        validate(name, sortOrder)
    }

    fun update(
        parentId: Long?,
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
        validateParent(parentId)
        this.parentId = parentId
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
        require(name.isNotBlank()) { "메뉴 이름은 필수입니다." }
        require(sortOrder >= 0) { "정렬 순서는 0 이상이어야 합니다." }
    }

    // 하위 메뉴까지 포함한 순환 검사는 MenuService에서 한다.
    private fun validateParent(parentId: Long?) {
        require(parentId == null || parentId != id) { "자기 자신을 상위 메뉴로 지정할 수 없습니다." }
    }
}
