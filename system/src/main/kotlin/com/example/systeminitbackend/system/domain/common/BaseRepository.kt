package com.example.systeminitbackend.system.domain.common

import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
import org.springframework.data.repository.NoRepositoryBean
import org.springframework.data.repository.Repository

/**
 * 도메인 Repository의 기본 메서드. 삭제된 행은 엔티티의 @SQLRestriction으로 제외된다.
 * 이 메서드가 다 필요하지 않은 도메인은 Repository를 직접 상속한다.
 */
@NoRepositoryBean
interface BaseRepository<T : BaseEntity> : Repository<T, Long> {
    fun save(entity: T): T

    fun findById(id: Long): T?

    fun findAll(pageable: Pageable): Slice<T>

    fun count(): Long
}
