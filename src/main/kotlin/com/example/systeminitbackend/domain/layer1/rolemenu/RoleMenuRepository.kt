package com.example.systeminitbackend.domain.layer1.rolemenu

import com.example.systeminitbackend.domain.common.BaseRepository

interface RoleMenuRepository : BaseRepository<RoleMenu> {
    fun existsByRoleIdAndMenuId(roleId: Long, menuId: Long): Boolean
}
