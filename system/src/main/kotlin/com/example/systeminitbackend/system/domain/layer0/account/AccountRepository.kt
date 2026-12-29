package com.example.systeminitbackend.system.domain.layer0.account

import com.example.systeminitbackend.system.domain.common.BaseRepository
import org.springframework.data.jpa.repository.Query

interface AccountRepository : BaseRepository<Account> {
    @Query("select count(*) > 0 from account where login_id = :loginId", nativeQuery = true)
    fun existsLoginIdIncludingDeleted(loginId: String): Boolean

    @Query(
        "select count(*) > 0 from account where email = :email and (:excludedId is null or id <> :excludedId)",
        nativeQuery = true,
    )
    fun existsEmailIncludingDeleted(email: String, excludedId: Long?): Boolean
}
