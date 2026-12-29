package com.example.systeminitbackend.system.domain.layer0.menu

import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class MenuService(
    private val menuRepository: MenuRepository,
) {

    @Transactional
    fun create(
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
    ): Menu {
        require(!menuRepository.existsByCode(code)) { "이미 사용 중인 메뉴 코드입니다. code=$code" }
        parentId?.let(::getById)
        val menu = Menu(
            parentId = parentId,
            code = code,
            name = name,
            labelKey = labelKey,
            type = type,
            path = path,
            icon = icon,
            sortOrder = sortOrder,
            scope = scope,
            enabled = enabled,
        )
        return menuRepository.save(menu)
    }

    fun getById(id: Long): Menu =
        menuRepository.findById(id) ?: throw NoSuchElementException("메뉴를 찾을 수 없습니다. id=$id")

    fun getAll(pageable: Pageable): Slice<Menu> = menuRepository.findAll(pageable)

    fun count(): Long = menuRepository.count()

    @Transactional
    fun update(
        id: Long,
        parentId: Long?,
        name: String,
        labelKey: String?,
        type: MenuType,
        path: String?,
        icon: String?,
        sortOrder: Int,
        scope: MenuScope,
        enabled: Boolean,
    ): Menu {
        val menu = getById(id)
        validateParent(id, parentId)
        menu.update(
            parentId = parentId,
            name = name,
            labelKey = labelKey,
            type = type,
            path = path,
            icon = icon,
            sortOrder = sortOrder,
            scope = scope,
            enabled = enabled,
        )
        return menu
    }

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }

    // 상위 메뉴를 따라 올라가며 자기 자신이 나오면 트리가 순환한다.
    private fun validateParent(id: Long, parentId: Long?) {
        var ancestorId = parentId
        while (ancestorId != null) {
            require(ancestorId != id) { "자기 자신이나 하위 메뉴를 상위 메뉴로 지정할 수 없습니다." }
            ancestorId = getById(ancestorId).parentId
        }
    }
}
