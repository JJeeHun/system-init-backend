package com.example.systeminitbackend.system.application.account

import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import com.example.systeminitbackend.system.domain.layer1.accountmenu.AccountMenuService
import com.example.systeminitbackend.system.domain.layer1.accountpermissiongroup.AccountPermissionGroupService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AccountFacade(
    private val accountService: AccountService,
    private val accountPermissionGroupService: AccountPermissionGroupService,
    private val accountMenuService: AccountMenuService,
) {

    @Transactional
    fun delete(id: Long) {
        accountService.delete(id)
        accountPermissionGroupService.deleteAllByAccountId(id)
        accountMenuService.deleteAllByAccountId(id)
    }
}
