package com.example.systeminitbackend.system

import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import com.example.systeminitbackend.system.domain.layer0.account.PasswordEncoder
import com.example.systeminitbackend.system.domain.layer0.commoncode.CommonCodeService
import com.example.systeminitbackend.system.domain.layer0.menu.MenuService
import com.example.systeminitbackend.system.domain.layer0.permission.PermissionService
import com.example.systeminitbackend.system.domain.layer0.permissiongroup.PermissionGroupService
import org.springframework.boot.ApplicationRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.context.annotation.Bean
import org.springframework.data.domain.AuditorAware
import org.springframework.data.jpa.repository.config.EnableJpaAuditing
import org.springframework.transaction.support.TransactionTemplate
import java.util.Optional

@SpringBootApplication
@EnableJpaAuditing
class SystemTestApplication {

    @Bean
    fun auditorAware(): AuditorAware<Long> = AuditorAware { Optional.of(0L) }

    @Bean
    fun passwordEncoder(): PasswordEncoder = object : PasswordEncoder {
        override fun encode(rawPassword: String): String = rawPassword.reversed()

        override fun matches(rawPassword: String, encodedPassword: String): Boolean =
            rawPassword.reversed() == encodedPassword
    }

    @Bean
    fun warmUp(
        transactionTemplate: TransactionTemplate,
        accountService: AccountService,
        commonCodeService: CommonCodeService,
        menuService: MenuService,
        permissionService: PermissionService,
        permissionGroupService: PermissionGroupService,
    ): ApplicationRunner = ApplicationRunner {
        transactionTemplate.executeWithoutResult { status ->
            accountService.registerFixture()
            commonCodeService.createCodeFixture(commonCodeService.createGroupFixture().id!!)
            menuService.createFixture()
            permissionService.createFixture()
            permissionGroupService.createFixture()
            status.setRollbackOnly()
        }
    }
}
