package com.example.systeminitbackend.system.domain.layer0.systemsetting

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
class SystemSetting(
    settingKey: String,
    settingValue: String,
    description: String?,
) : BaseEntity() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null

    @Column(nullable = false, length = 100, updatable = false)
    var settingKey: String = settingKey
        protected set

    @Column(nullable = false, length = 1000)
    var settingValue: String = settingValue
        protected set

    @Column(length = 255)
    var description: String? = description
        protected set

    init {
        requireDomain(settingKey.isNotBlank(), "system.systemSetting.settingKey.required")
    }

    fun update(settingValue: String, description: String?) {
        this.settingValue = settingValue
        this.description = description
    }
}
