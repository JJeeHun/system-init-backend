package com.example.systeminitbackend.presentation.commoncode

import com.example.systeminitbackend.system.domain.layer0.commoncode.CommonCode
import com.example.systeminitbackend.system.domain.layer0.commoncode.CommonCodeGroup

data class CommonCodeGroupResponse(
    val id: Long,
    val code: String,
    val name: String,
    val description: String?,
    val sortOrder: Int,
    val enabled: Boolean,
) {
    companion object {
        fun from(group: CommonCodeGroup): CommonCodeGroupResponse = CommonCodeGroupResponse(
            id = group.id!!,
            code = group.code,
            name = group.name,
            description = group.description,
            sortOrder = group.sortOrder,
            enabled = group.enabled,
        )
    }
}

data class CommonCodeResponse(
    val id: Long,
    val groupId: Long,
    val code: String,
    val name: String,
    val description: String?,
    val sortOrder: Int,
    val enabled: Boolean,
) {
    companion object {
        fun from(commonCode: CommonCode): CommonCodeResponse = CommonCodeResponse(
            id = commonCode.id!!,
            groupId = commonCode.groupId,
            code = commonCode.code,
            name = commonCode.name,
            description = commonCode.description,
            sortOrder = commonCode.sortOrder,
            enabled = commonCode.enabled,
        )
    }
}
