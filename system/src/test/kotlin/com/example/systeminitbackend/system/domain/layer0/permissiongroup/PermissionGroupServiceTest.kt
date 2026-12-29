package com.example.systeminitbackend.system.domain.layer0.permissiongroup

import com.example.systeminitbackend.system.createFixture
import com.example.systeminitbackend.system.domain.common.DomainException
import com.example.systeminitbackend.system.uniqueValue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Timeout
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertFailsWith
import kotlin.test.assertNotEquals

@SpringBootTest
@Timeout(1)
class PermissionGroupServiceTest @Autowired constructor(
    private val permissionGroupService: PermissionGroupService,
) {

    @Test
    fun `권한그룹 코드는 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val code = uniqueValue("group")
        val permissionGroup = permissionGroupService.createFixture(code = code)

        assertFailsWith<DomainException> { permissionGroupService.createFixture(code = code) }

        permissionGroupService.delete(permissionGroup.id!!)
        assertNotEquals(permissionGroup.id, permissionGroupService.createFixture(code = code).id)
    }
}
