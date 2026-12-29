package com.example.systeminitbackend.system.domain.layer1.rolemenu

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface RoleMenuRepository : BaseRepository<RoleMenu> {
    fun existsByRoleIdAndMenuId(roleId: Long, menuId: Long): Boolean
}
