package com.example.systeminitbackend.presentation.notification

import com.example.systeminitbackend.presentation.common.CountResult
import com.example.systeminitbackend.presentation.common.SliceResult
import com.example.systeminitbackend.presentation.common.withIdTiebreaker
import com.example.systeminitbackend.query.notification.NotificationQueryRepository
import com.example.systeminitbackend.system.domain.layer1.notification.NotificationService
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
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@Tag(name = "Notification", description = "알림")
@RestController
@RequestMapping("/api/v1/notifications")
class NotificationController(
    private val notificationService: NotificationService,
    private val notificationQueryRepository: NotificationQueryRepository,
) {

    @Operation(summary = "알림 생성")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody request: CreateNotificationRequest): NotificationResponse =
        NotificationResponse.from(
            notificationService.create(
                recipientId = request.recipientId,
                title = request.title,
                content = request.content,
                linkPath = request.linkPath,
            ),
        )

    @Operation(summary = "알림 단건 조회")
    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): NotificationResponse = NotificationResponse.from(notificationService.getById(id))

    @Operation(summary = "알림 목록 조회")
    @GetMapping
    fun getAll(
        @ParameterObject @PageableDefault(size = 20, sort = ["id"], direction = Sort.Direction.DESC)
        pageable: Pageable,
    ): SliceResult<NotificationResponse> =
        SliceResult.from(notificationQueryRepository.findAll(pageable.withIdTiebreaker()), NotificationResponse::from)

    @Operation(summary = "알림 전체 건수 조회")
    @GetMapping("/count")
    fun count(): CountResult = CountResult(notificationQueryRepository.count())

    @Operation(summary = "알림 읽음 처리")
    @PatchMapping("/{id}/read")
    fun markAsRead(@PathVariable id: Long): NotificationResponse =
        NotificationResponse.from(notificationService.markAsRead(id))

    @Operation(summary = "알림 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) {
        notificationService.delete(id)
    }
}
