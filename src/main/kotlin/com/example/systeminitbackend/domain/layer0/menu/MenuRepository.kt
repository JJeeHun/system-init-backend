package com.example.systeminitbackend.domain.layer0.menu

import com.example.systeminitbackend.domain.common.BaseRepository

interface MenuRepository : BaseRepository<Menu> {
    fun existsByCode(code: String): Boolean
}
