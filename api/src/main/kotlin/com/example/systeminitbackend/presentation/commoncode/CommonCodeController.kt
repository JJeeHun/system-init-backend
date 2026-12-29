package com.example.systeminitbackend.presentation.commoncode

import com.example.systeminitbackend.presentation.common.CountResult
import com.example.systeminitbackend.presentation.common.SliceResult
import com.example.systeminitbackend.presentation.common.withIdTiebreaker
import com.example.systeminitbackend.query.commoncode.CommonCodeQueryRepository
import com.example.systeminitbackend.system.domain.layer0.commoncode.CommonCodeService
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

@Tag(name = "CommonCode", description = "공통코드")
@RestController
@RequestMapping("/api/v1/common-codes")
class CommonCodeController(
    private val commonCodeService: CommonCodeService,
    private val commonCodeQueryRepository: CommonCodeQueryRepository,
) {

    @Operation(summary = "공통코드 생성")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody request: CreateCommonCodeRequest): CommonCodeResponse =
        CommonCodeResponse.from(
            commonCodeService.createCode(
                groupId = request.groupId,
                code = request.code,
                name = request.name,
                description = request.description,
                sortOrder = request.sortOrder,
                enabled = request.enabled,
            ),
        )

    @Operation(summary = "공통코드 단건 조회")
    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): CommonCodeResponse = CommonCodeResponse.from(commonCodeService.getCodeById(id))

    @Operation(summary = "공통코드 목록 조회")
    @GetMapping
    fun getAll(
        @ParameterObject @PageableDefault(size = 20, sort = ["id"], direction = Sort.Direction.DESC)
        pageable: Pageable,
    ): SliceResult<CommonCodeResponse> =
        SliceResult.from(commonCodeQueryRepository.findAll(pageable.withIdTiebreaker()), CommonCodeResponse::from)

    @Operation(summary = "공통코드 전체 건수 조회")
    @GetMapping("/count")
    fun count(): CountResult = CountResult(commonCodeQueryRepository.count())

    @Operation(summary = "공통코드 수정")
    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody request: UpdateCommonCodeRequest): CommonCodeResponse =
        CommonCodeResponse.from(
            commonCodeService.updateCode(id, request.name, request.description, request.sortOrder, request.enabled),
        )

    @Operation(summary = "공통코드 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) {
        commonCodeService.deleteCode(id)
    }
}
