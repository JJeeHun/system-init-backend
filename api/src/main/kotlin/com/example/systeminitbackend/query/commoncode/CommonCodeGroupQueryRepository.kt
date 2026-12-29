package com.example.systeminitbackend.query.commoncode

import com.example.systeminitbackend.system.domain.layer0.commoncode.CommonCodeGroup
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
import org.springframework.data.repository.Repository

interface CommonCodeGroupQueryRepository : Repository<CommonCodeGroup, Long> {
    fun findAll(pageable: Pageable): Slice<CommonCodeGroup>

    fun count(): Long
}
