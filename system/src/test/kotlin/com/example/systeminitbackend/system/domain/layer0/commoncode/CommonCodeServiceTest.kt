package com.example.systeminitbackend.system.domain.layer0.commoncode

import com.example.systeminitbackend.system.createCodeFixture
import com.example.systeminitbackend.system.createGroupFixture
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
class CommonCodeServiceTest @Autowired constructor(
    private val commonCodeService: CommonCodeService,
) {

    @Test
    fun `공통코드 그룹 코드는 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val code = uniqueValue("group")
        val group = commonCodeService.createGroupFixture(code = code)

        assertFailsWith<DomainException> { commonCodeService.createGroupFixture(code = code) }

        commonCodeService.deleteGroup(group.id!!)
        assertNotEquals(group.id, commonCodeService.createGroupFixture(code = code).id)
    }

    @Test
    fun `같은 그룹 안에서 공통코드는 중복 등록할 수 없고 삭제 후에는 새로 등록된다`() {
        val groupId = commonCodeService.createGroupFixture().id!!
        val code = uniqueValue("code")
        val commonCode = commonCodeService.createCodeFixture(groupId, code = code)

        assertFailsWith<DomainException> { commonCodeService.createCodeFixture(groupId, code = code) }

        commonCodeService.deleteCode(commonCode.id!!)
        assertNotEquals(commonCode.id, commonCodeService.createCodeFixture(groupId, code = code).id)
    }

    @Test
    fun `공통코드 그룹을 삭제하면 그룹의 공통코드도 삭제된다`() {
        val groupId = commonCodeService.createGroupFixture().id!!
        val commonCode = commonCodeService.createCodeFixture(groupId)

        commonCodeService.deleteGroup(groupId)

        assertFailsWith<NoSuchElementException> { commonCodeService.getCodeById(commonCode.id!!) }
    }
}
