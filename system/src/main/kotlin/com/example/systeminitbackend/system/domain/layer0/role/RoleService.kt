package com.example.systeminitbackend.system.domain.layer0.role

import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class RoleService(
    private val roleRepository: RoleRepository,
) {

    @Transactional
    fun create(
        code: String,
        name: String,
        description: String?,
        enabled: Boolean,
    ): Role {
        require(!roleRepository.existsByCode(code)) { "이미 사용 중인 역할 코드입니다. code=$code" }
        val role = Role(
            code = code,
            name = name,
            description = description,
            enabled = enabled,
        )
        return roleRepository.save(role)
    }

    fun getById(id: Long): Role =
        roleRepository.findById(id) ?: throw NoSuchElementException("역할을 찾을 수 없습니다. id=$id")

    fun getAll(pageable: Pageable): Slice<Role> = roleRepository.findAll(pageable)

    fun count(): Long = roleRepository.count()

    @Transactional
    fun update(
        id: Long,
        name: String,
        description: String?,
        enabled: Boolean,
    ): Role {
        val role = getById(id)
        role.update(
            name = name,
            description = description,
            enabled = enabled,
        )
        return role
    }

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }
}
