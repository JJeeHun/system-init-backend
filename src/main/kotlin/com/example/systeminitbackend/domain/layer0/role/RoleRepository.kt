package com.example.systeminitbackend.domain.layer0.role

import com.example.systeminitbackend.domain.common.BaseRepository

interface RoleRepository : BaseRepository<Role> {
    fun existsByCode(code: String): Boolean
}
