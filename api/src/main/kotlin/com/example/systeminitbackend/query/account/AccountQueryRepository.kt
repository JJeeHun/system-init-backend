package com.example.systeminitbackend.query.account

import com.example.systeminitbackend.system.domain.layer0.account.Account
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
import org.springframework.data.repository.Repository

interface AccountQueryRepository : Repository<Account, Long> {
    fun findAll(pageable: Pageable): Slice<Account>

    fun count(): Long
}
