package com.example.systeminitbackend.system.domain.layer0.commoncode

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface CommonCodeGroupRepository : BaseRepository<CommonCodeGroup> {
    fun existsByCode(code: String): Boolean
}
