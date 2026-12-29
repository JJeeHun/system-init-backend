package com.example.systeminitbackend.system.domain.layer0.role

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface RoleRepository : BaseRepository<Role> {
    fun existsByCode(code: String): Boolean
}
