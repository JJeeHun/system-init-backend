package com.example.systeminitbackend.system.domain.layer0.commoncode

import org.springframework.data.repository.Repository

interface CommonCodeRepository : Repository<CommonCode, Long> {
    fun findById(id: Long): CommonCode?
}
