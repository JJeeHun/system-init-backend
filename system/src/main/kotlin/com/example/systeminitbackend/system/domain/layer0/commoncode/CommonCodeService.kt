package com.example.systeminitbackend.system.domain.layer0.commoncode

import com.example.systeminitbackend.system.domain.common.requireDomain
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class CommonCodeService(
    private val commonCodeGroupRepository: CommonCodeGroupRepository,
    private val commonCodeRepository: CommonCodeRepository,
) {

    @Transactional
    fun createGroup(
        code: String,
        name: String,
        description: String?,
        sortOrder: Int,
        enabled: Boolean,
    ): CommonCodeGroup {
        requireDomain(!commonCodeGroupRepository.existsByCode(code), "system.commonCodeGroup.code.duplicate", code)
        val group = CommonCodeGroup(
            code = code,
            name = name,
            description = description,
            sortOrder = sortOrder,
            enabled = enabled,
        )
        return commonCodeGroupRepository.save(group)
    }

    fun getGroupById(id: Long): CommonCodeGroup =
        commonCodeGroupRepository.findById(id)
            ?: throw NoSuchElementException("system.commonCodeGroup.notFound")

    @Transactional
    fun updateGroup(id: Long, name: String, description: String?, sortOrder: Int, enabled: Boolean): CommonCodeGroup {
        val group = getGroupById(id)
        group.update(name, description, sortOrder, enabled)
        return group
    }

    @Transactional
    fun deleteGroup(id: Long) {
        getGroupById(id).delete()
    }

    @Transactional
    fun createCode(
        groupId: Long,
        code: String,
        name: String,
        description: String?,
        sortOrder: Int,
        enabled: Boolean,
    ): CommonCode {
        return getGroupById(groupId).addCode(
            code = code,
            name = name,
            description = description,
            sortOrder = sortOrder,
            enabled = enabled,
        )
    }

    fun getCodeById(id: Long): CommonCode =
        commonCodeRepository.findById(id)
            ?: throw NoSuchElementException("system.commonCode.notFound")

    @Transactional
    fun updateCode(id: Long, name: String, description: String?, sortOrder: Int, enabled: Boolean): CommonCode {
        val commonCode = getCodeById(id)
        commonCode.update(name, description, sortOrder, enabled)
        return commonCode
    }

    @Transactional
    fun deleteCode(id: Long) {
        getCodeById(id).delete()
    }
}
