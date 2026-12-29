package com.example.systeminitbackend.system.domain.layer0.systemsetting

import com.example.systeminitbackend.system.domain.common.BaseRepository

interface SystemSettingRepository : BaseRepository<SystemSetting> {
    fun existsBySettingKey(settingKey: String): Boolean
}
