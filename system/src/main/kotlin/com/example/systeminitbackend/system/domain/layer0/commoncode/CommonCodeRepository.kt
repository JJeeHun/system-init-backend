package com.example.systeminitbackend.system.domain.layer0.commoncode

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface CommonCodeRepository : BaseRepository<CommonCode> {
    fun existsByGroupIdAndCode(groupId: Long, code: String): Boolean
}
