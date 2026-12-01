package com.example.systeminitbackend.domain.layer0.commoncode

import com.example.systeminitbackend.domain.common.BaseRepository

interface CommonCodeRepository : BaseRepository<CommonCode> {
    fun existsByGroupIdAndCode(groupId: Long, code: String): Boolean
}
