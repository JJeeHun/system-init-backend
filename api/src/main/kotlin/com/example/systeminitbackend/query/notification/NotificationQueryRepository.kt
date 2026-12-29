package com.example.systeminitbackend.query.notification

import com.example.systeminitbackend.system.domain.layer1.notification.Notification
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
import org.springframework.data.repository.Repository

interface NotificationQueryRepository : Repository<Notification, Long> {
    fun findAll(pageable: Pageable): Slice<Notification>

    fun count(): Long
}
