package com.example.systeminitbackend.system.domain.layer0.commoncode

import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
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
        require(!commonCodeGroupRepository.existsByCode(code)) { "이미 사용 중인 공통코드 그룹 코드입니다. code=$code" }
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
            ?: throw NoSuchElementException("공통코드 그룹을 찾을 수 없습니다. id=$id")

    fun getAllGroups(pageable: Pageable): Slice<CommonCodeGroup> = commonCodeGroupRepository.findAll(pageable)

    fun countGroups(): Long = commonCodeGroupRepository.count()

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
        getGroupById(groupId)
        require(!commonCodeRepository.existsByGroupIdAndCode(groupId, code)) {
            "이미 사용 중인 공통코드입니다. groupId=$groupId, code=$code"
        }
        val commonCode = CommonCode(
            groupId = groupId,
            code = code,
            name = name,
            description = description,
            sortOrder = sortOrder,
            enabled = enabled,
        )
        return commonCodeRepository.save(commonCode)
    }

    fun getCodeById(id: Long): CommonCode =
        commonCodeRepository.findById(id)
            ?: throw NoSuchElementException("공통코드를 찾을 수 없습니다. id=$id")

    fun getAllCodes(pageable: Pageable): Slice<CommonCode> = commonCodeRepository.findAll(pageable)

    fun countCodes(): Long = commonCodeRepository.count()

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
