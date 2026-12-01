package com.example.systeminitbackend.domain.layer0.commoncode

import com.example.systeminitbackend.domain.common.BaseRepository

interface CommonCodeGroupRepository : BaseRepository<CommonCodeGroup> {
    fun existsByCode(code: String): Boolean
}
