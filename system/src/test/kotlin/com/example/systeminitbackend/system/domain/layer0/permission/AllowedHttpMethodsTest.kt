package com.example.systeminitbackend.system.domain.layer0.permission

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class AllowedHttpMethodsTest {

    @Test
    fun `HTTP 메서드마다 해당 플래그로 허용 여부를 판정한다`() {
        val methods = AllowedHttpMethods(
            canGet = true,
            canPost = false,
            canPut = true,
            canPatch = false,
            canDelete = true,
        )

        assertEquals(
            listOf(true, false, true, false, true),
            PermissionHttpMethod.entries.map(methods::allows),
        )
    }
}
