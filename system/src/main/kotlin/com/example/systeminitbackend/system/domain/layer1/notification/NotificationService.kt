package com.example.systeminitbackend.system.domain.layer1.notification

import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class NotificationService(
    private val notificationRepository: NotificationRepository,
    private val accountService: AccountService,
) {

    @Transactional
    fun create(recipientId: Long, title: String, content: String, linkPath: String?): Notification {
        accountService.getById(recipientId)
        val notification = Notification(
            recipientId = recipientId,
            title = title,
            content = content,
            linkPath = linkPath,
        )
        return notificationRepository.save(notification)
    }

    fun getById(id: Long): Notification =
        notificationRepository.findById(id)
            ?: throw NoSuchElementException("system.notification.notFound")

    @Transactional
    fun markAsRead(id: Long): Notification {
        val notification = getById(id)
        notification.markAsRead()
        return notification
    }

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }
}
