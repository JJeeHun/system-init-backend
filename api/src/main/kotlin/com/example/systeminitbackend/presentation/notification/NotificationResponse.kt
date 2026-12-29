package com.example.systeminitbackend.presentation.notification

import com.example.systeminitbackend.system.domain.layer1.notification.Notification
import java.time.LocalDateTime

data class NotificationResponse(
    val id: Long,
    val recipientId: Long,
    val title: String,
    val content: String,
    val linkPath: String?,
    val isRead: Boolean,
    val readAt: LocalDateTime?,
) {
    companion object {
        fun from(notification: Notification): NotificationResponse = NotificationResponse(
            id = notification.id!!,
            recipientId = notification.recipientId,
            title = notification.title,
            content = notification.content,
            linkPath = notification.linkPath,
            isRead = notification.isRead,
            readAt = notification.readAt,
        )
    }
}
