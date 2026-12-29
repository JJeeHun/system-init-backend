package com.example.systeminitbackend.system.domain.layer0.menu

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class MenuAccessTest {

    @Test
    fun `동작마다 해당 플래그로 허용 여부를 판정한다`() {
        val access = MenuAccess(canView = true, canCreate = false, canUpdate = true, canDelete = false)

        assertEquals(
            listOf(true, false, true, false),
            MenuAction.entries.map(access::allows),
        )
    }

    @Test
    fun `합집합은 플래그마다 둘 중 하나라도 허용하면 허용한다`() {
        val viewOnly = MenuAccess(canView = true, canCreate = false, canUpdate = false, canDelete = false)
        val updateOnly = MenuAccess(canView = false, canCreate = false, canUpdate = true, canDelete = false)

        assertEquals(
            listOf(true, false, true, false),
            MenuAction.entries.map(viewOnly.union(updateOnly)::allows),
        )
    }
}
