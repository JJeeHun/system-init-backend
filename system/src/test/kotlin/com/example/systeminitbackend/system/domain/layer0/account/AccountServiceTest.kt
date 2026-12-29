package com.example.systeminitbackend.system.domain.layer0.account

import com.example.systeminitbackend.system.domain.common.DomainException
import com.example.systeminitbackend.system.registerFixture
import com.example.systeminitbackend.system.uniqueValue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Timeout
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

@SpringBootTest
@Timeout(1)
class AccountServiceTest @Autowired constructor(
    private val accountService: AccountService,
) {

    @Test
    fun `같은 로그인 ID로 두 번 등록할 수 없다`() {
        val loginId = uniqueValue("login")
        accountService.registerFixture(loginId = loginId)

        assertFailsWith<DomainException> { accountService.registerFixture(loginId = loginId) }
    }

    @Test
    fun `다른 계정이 쓰는 이메일로 바꿀 수 없다`() {
        val email = accountService.registerFixture().email
        val account = accountService.registerFixture()

        assertFailsWith<DomainException> {
            accountService.updateProfile(account.id!!, account.name, email, account.centerCode)
        }
    }

    @Test
    fun `역할을 지정하지 않으면 USER로 등록된다`() {
        assertEquals(Role.USER, accountService.registerFixture().role)
    }
}
