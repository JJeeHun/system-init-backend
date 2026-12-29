package com.example.systeminitbackend.system.domain.layer1.notification

import com.example.systeminitbackend.system.domain.common.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.hibernate.annotations.SQLRestriction
import java.time.LocalDateTime

@Entity
@SQLRestriction("deleted = false")
class Notification(
    recipientId: Long,
    title: String,
    content: String,
    linkPath: String?,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false, updatable = false)
    var recipientId: Long = recipientId
        protected set

    @Column(nullable = false, length = 100)
    var title: String = title
        protected set

    @Column(nullable = false, length = 1000)
    var content: String = content
        protected set

    @Column(length = 200)
    var linkPath: String? = linkPath
        protected set

    @Column(nullable = false)
    var isRead: Boolean = false
        protected set

    var readAt: LocalDateTime? = null
        protected set

    init {
        require(title.isNotBlank()) { "알림 제목은 필수입니다." }
        require(content.isNotBlank()) { "알림 내용은 필수입니다." }
    }

    fun markAsRead() {
        if (isRead) return
        this.isRead = true
        this.readAt = LocalDateTime.now()
    }
}
