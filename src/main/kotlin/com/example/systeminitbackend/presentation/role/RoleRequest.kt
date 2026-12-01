package com.example.systeminitbackend.presentation.role

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateRoleRequest(
    @field:NotBlank @field:Size(max = 50)
    val code: String,
    @field:NotBlank @field:Size(max = 50)
    val name: String,
    @field:Size(max = 255)
    val description: String? = null,
    val enabled: Boolean = true,
)

data class UpdateRoleRequest(
    @field:NotBlank @field:Size(max = 50)
    val name: String,
    @field:Size(max = 255)
    val description: String? = null,
    val enabled: Boolean = true,
)
