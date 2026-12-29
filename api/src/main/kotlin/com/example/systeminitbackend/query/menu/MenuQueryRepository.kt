package com.example.systeminitbackend.query.menu

import com.example.systeminitbackend.system.domain.layer0.menu.Menu
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
import org.springframework.data.repository.Repository

interface MenuQueryRepository : Repository<Menu, Long> {
    fun findAll(pageable: Pageable): Slice<Menu>

    fun count(): Long
}
