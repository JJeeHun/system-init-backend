package com.example.systeminitbackend.presentation.commoncode

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PositiveOrZero
import jakarta.validation.constraints.Size

data class CreateCommonCodeGroupRequest(
    @field:NotBlank @field:Size(max = 50)
    val code: String,
    @field:NotBlank @field:Size(max = 50)
    val name: String,
    @field:Size(max = 255)
    val description: String? = null,
    @field:PositiveOrZero
    val sortOrder: Int = 0,
    val enabled: Boolean = true,
)

data class UpdateCommonCodeGroupRequest(
    @field:NotBlank @field:Size(max = 50)
    val name: String,
    @field:Size(max = 255)
    val description: String? = null,
    @field:PositiveOrZero
    val sortOrder: Int = 0,
    val enabled: Boolean = true,
)

data class CreateCommonCodeRequest(
    val groupId: Long,
    @field:NotBlank @field:Size(max = 50)
    val code: String,
    @field:NotBlank @field:Size(max = 50)
    val name: String,
    @field:Size(max = 255)
    val description: String? = null,
    @field:PositiveOrZero
    val sortOrder: Int = 0,
    val enabled: Boolean = true,
)

data class UpdateCommonCodeRequest(
    @field:NotBlank @field:Size(max = 50)
    val name: String,
    @field:Size(max = 255)
    val description: String? = null,
    @field:PositiveOrZero
    val sortOrder: Int = 0,
    val enabled: Boolean = true,
)
