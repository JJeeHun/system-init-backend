package com.example.systeminitbackend.system.domain.layer0.permission

import com.example.systeminitbackend.system.domain.common.BaseRepository
import org.springframework.data.jpa.repository.Query

interface PermissionRepository : BaseRepository<Permission> {
    @Query(
        """
        select count(p) > 0
        from Permission p
        left join p.parent parent
        where parent.id is null and p.pathSegment = :pathSegment
        """,
    )
    fun existsRootByPathSegment(pathSegment: String): Boolean
}
