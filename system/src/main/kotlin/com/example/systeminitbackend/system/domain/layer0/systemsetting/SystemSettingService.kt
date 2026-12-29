package com.example.systeminitbackend.system.domain.layer0.systemsetting

import com.example.systeminitbackend.system.domain.common.requireDomain
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class SystemSettingService(
    private val systemSettingRepository: SystemSettingRepository,
) {

    @Transactional
    fun create(settingKey: String, settingValue: String, description: String?): SystemSetting {
        requireDomain(
            !systemSettingRepository.existsBySettingKey(settingKey),
            "system.systemSetting.settingKey.duplicate",
            settingKey,
        )
        val systemSetting = SystemSetting(
            settingKey = settingKey,
            settingValue = settingValue,
            description = description,
        )
        return systemSettingRepository.save(systemSetting)
    }

    fun getById(id: Long): SystemSetting =
        systemSettingRepository.findById(id) ?: throw NoSuchElementException("system.systemSetting.notFound")

    @Transactional
    fun update(id: Long, settingValue: String, description: String?): SystemSetting {
        val systemSetting = getById(id)
        systemSetting.update(settingValue, description)
        return systemSetting
    }

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }
}
