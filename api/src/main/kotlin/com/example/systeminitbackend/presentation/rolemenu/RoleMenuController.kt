package com.example.systeminitbackend.presentation.rolemenu

import com.example.systeminitbackend.presentation.common.CountResult
import com.example.systeminitbackend.presentation.common.SliceResult
import com.example.systeminitbackend.presentation.common.withIdTiebreaker
import com.example.systeminitbackend.system.domain.layer1.rolemenu.RoleMenuService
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

@Tag(name = "RoleMenu", description = "역할별 메뉴 권한")
@RestController
@RequestMapping("/api/v1/role-menus")
class RoleMenuController(
    private val roleMenuService: RoleMenuService,
) {

    @Operation(summary = "역할 메뉴 권한 생성")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody request: CreateRoleMenuRequest): RoleMenuResponse =
        RoleMenuResponse.from(
            roleMenuService.create(
                roleId = request.roleId,
                menuId = request.menuId,
                canView = request.canView,
                canCreate = request.canCreate,
                canUpdate = request.canUpdate,
                canDelete = request.canDelete,
            ),
        )

    @Operation(summary = "역할 메뉴 권한 단건 조회")
    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): RoleMenuResponse = RoleMenuResponse.from(roleMenuService.getById(id))

    @Operation(summary = "역할 메뉴 권한 목록 조회")
    @GetMapping
    fun getAll(
        @ParameterObject @PageableDefault(size = 20, sort = ["id"], direction = Sort.Direction.DESC)
        pageable: Pageable,
    ): SliceResult<RoleMenuResponse> =
        SliceResult.from(roleMenuService.getAll(pageable.withIdTiebreaker()), RoleMenuResponse::from)

    @Operation(summary = "역할 메뉴 권한 전체 건수 조회")
    @GetMapping("/count")
    fun count(): CountResult = CountResult(roleMenuService.count())

    @Operation(summary = "역할 메뉴 권한 변경")
    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody request: UpdateRoleMenuRequest): RoleMenuResponse =
        RoleMenuResponse.from(
            roleMenuService.changePermissions(
                id = id,
                canView = request.canView,
                canCreate = request.canCreate,
                canUpdate = request.canUpdate,
                canDelete = request.canDelete,
            ),
        )

    @Operation(summary = "역할 메뉴 권한 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) {
        roleMenuService.delete(id)
    }
}
