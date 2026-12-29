package com.example.systeminitbackend.system.domain.layer0.menu

import com.example.systeminitbackend.system.domain.common.requireDomain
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
        requireDomain(!menuRepository.existsByCode(code), "system.menu.code.duplicate", code)
        val menu = Menu(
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
        parentId?.let(::getById)?.addChild(menu)
        return menuRepository.save(menu)
    }

    fun getById(id: Long): Menu =
        menuRepository.findById(id) ?: throw NoSuchElementException("system.menu.notFound")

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
        menu.update(
            parent = parentId?.let(::getById),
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
    internal fun delete(id: Long) {
        getById(id).delete()
    }
}
