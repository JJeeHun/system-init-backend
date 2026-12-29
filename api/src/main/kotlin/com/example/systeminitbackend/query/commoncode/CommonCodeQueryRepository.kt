package com.example.systeminitbackend.query.commoncode

import com.example.systeminitbackend.system.domain.layer0.commoncode.CommonCode
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
import org.springframework.data.repository.Repository

interface CommonCodeQueryRepository : Repository<CommonCode, Long> {
    fun findAll(pageable: Pageable): Slice<CommonCode>

    fun count(): Long
}
