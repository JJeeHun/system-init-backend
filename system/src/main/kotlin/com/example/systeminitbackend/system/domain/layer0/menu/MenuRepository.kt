package com.example.systeminitbackend.system.domain.layer0.menu

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface MenuRepository : BaseRepository<Menu> {
    fun existsByCode(code: String): Boolean
}
