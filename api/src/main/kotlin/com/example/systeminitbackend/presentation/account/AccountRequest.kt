package com.example.systeminitbackend.presentation.account

import com.example.systeminitbackend.system.domain.layer0.account.Role
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

data class CreateAccountRequest(
    @field:NotBlank @field:Size(max = 50)
    val loginId: String,
    @field:NotBlank @field:Size(min = 8, max = 100)
    val password: String,
    @field:NotBlank @field:Size(max = 50)
    val name: String,
    @field:NotBlank @field:Email @field:Size(max = 100)
    val email: String,
    @field:Size(max = 50)
    @field:Pattern(regexp = ".*\\S.*", message = "{api.account.centerCode.blank}")
    val centerCode: String? = null,
    val role: Role? = null,
    val enabled: Boolean = true,
)

data class UpdateAccountRequest(
    @field:NotBlank @field:Size(max = 50)
    val name: String,
    @field:NotBlank @field:Email @field:Size(max = 100)
    val email: String,
    @field:Size(max = 50)
    @field:Pattern(regexp = ".*\\S.*", message = "{api.account.centerCode.blank}")
    val centerCode: String? = null,
)
