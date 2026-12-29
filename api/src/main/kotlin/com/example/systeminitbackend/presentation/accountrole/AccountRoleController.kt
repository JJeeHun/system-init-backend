package com.example.systeminitbackend.presentation.accountrole

import com.example.systeminitbackend.presentation.common.CountResult
import com.example.systeminitbackend.presentation.common.SliceResult
import com.example.systeminitbackend.presentation.common.withIdTiebreaker
import com.example.systeminitbackend.system.domain.layer1.accountrole.AccountRoleService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.web.PageableDefault
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@Tag(name = "AccountRole", description = "계정별 역할")
@RestController
@RequestMapping("/api/v1/account-roles")
class AccountRoleController(
    private val accountRoleService: AccountRoleService,
) {

    @Operation(summary = "계정 역할 생성")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody request: CreateAccountRoleRequest): AccountRoleResponse =
        AccountRoleResponse.from(
            accountRoleService.create(
                accountId = request.accountId,
                roleId = request.roleId,
            ),
        )

    @Operation(summary = "계정 역할 단건 조회")
    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): AccountRoleResponse = AccountRoleResponse.from(accountRoleService.getById(id))

    @Operation(summary = "계정 역할 목록 조회")
    @GetMapping
    fun getAll(
        @ParameterObject @PageableDefault(size = 20, sort = ["id"], direction = Sort.Direction.DESC)
        pageable: Pageable,
    ): SliceResult<AccountRoleResponse> =
        SliceResult.from(accountRoleService.getAll(pageable.withIdTiebreaker()), AccountRoleResponse::from)

    @Operation(summary = "계정 역할 전체 건수 조회")
    @GetMapping("/count")
    fun count(): CountResult = CountResult(accountRoleService.count())

    @Operation(summary = "계정 역할 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) {
        accountRoleService.delete(id)
    }
}
