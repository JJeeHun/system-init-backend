package com.example.systeminitbackend.system.domain.layer0.file

import com.example.systeminitbackend.system.domain.common.BaseEntity
import com.example.systeminitbackend.system.domain.common.requireDomain
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.hibernate.annotations.SQLRestriction

@Entity
@SQLRestriction("deleted = false")
class StoredFile(
    originalName: String,
    storedPath: String,
    contentType: String,
    size: Long,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false, length = 255, updatable = false)
    var originalName: String = originalName
        protected set

    @Column(nullable = false, length = 500, updatable = false)
    var storedPath: String = storedPath
        protected set

    @Column(nullable = false, length = 100, updatable = false)
    var contentType: String = contentType
        protected set

    @Column(nullable = false, updatable = false)
    var size: Long = size
        protected set

    init {
        requireDomain(originalName.isNotBlank(), "system.storedFile.originalName.required")
        requireDomain(storedPath.isNotBlank(), "system.storedFile.storedPath.required")
        requireDomain(contentType.isNotBlank(), "system.storedFile.contentType.required")
        requireDomain(size >= 0, "system.storedFile.size.negative")
    }
}
