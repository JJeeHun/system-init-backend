package com.example.systeminitbackend.presentation.account

import com.example.systeminitbackend.presentation.common.CountResult
import com.example.systeminitbackend.presentation.common.SliceResult
import com.example.systeminitbackend.presentation.common.withIdTiebreaker
import com.example.systeminitbackend.query.account.AccountQueryRepository
import com.example.systeminitbackend.system.application.account.AccountFacade
import com.example.systeminitbackend.system.domain.layer0.account.AccountService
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
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@Tag(name = "Account", description = "계정")
@RestController
@RequestMapping("/api/v1/accounts")
class AccountController(
    private val accountService: AccountService,
    private val accountFacade: AccountFacade,
    private val accountQueryRepository: AccountQueryRepository,
) {

    @Operation(summary = "계정 생성")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody request: CreateAccountRequest): AccountResponse =
        AccountResponse.from(
            accountService.register(
                loginId = request.loginId,
                rawPassword = request.password,
                name = request.name,
                email = request.email,
                centerCode = request.centerCode,
                role = request.role,
                enabled = request.enabled,
            ),
        )

    @Operation(summary = "계정 단건 조회")
    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): AccountResponse = AccountResponse.from(accountService.getById(id))

    @Operation(summary = "계정 목록 조회")
    @GetMapping
    fun getAll(
        @ParameterObject @PageableDefault(size = 20, sort = ["id"], direction = Sort.Direction.DESC)
        pageable: Pageable,
    ): SliceResult<AccountResponse> =
        SliceResult.from(accountQueryRepository.findAll(pageable.withIdTiebreaker()), AccountResponse::from)

    @Operation(summary = "계정 전체 건수 조회")
    @GetMapping("/count")
    fun count(): CountResult = CountResult(accountQueryRepository.count())

    @Operation(summary = "계정 프로필 수정")
    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody request: UpdateAccountRequest): AccountResponse =
        AccountResponse.from(accountService.updateProfile(id, request.name, request.email, request.centerCode))

    @Operation(summary = "계정 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) {
        accountFacade.delete(id)
    }
}
