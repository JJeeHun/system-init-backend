package com.example.systeminitbackend.system.domain.layer1.accountpermissiongroup

import com.example.systeminitbackend.system.domain.common.requireDomain
import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import com.example.systeminitbackend.system.domain.layer0.permissiongroup.PermissionGroupService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class AccountPermissionGroupService(
    private val accountPermissionGroupRepository: AccountPermissionGroupRepository,
    private val accountService: AccountService,
    private val permissionGroupService: PermissionGroupService,
) {

    @Transactional
    fun create(
        accountId: Long,
        permissionGroupId: Long,
    ): AccountPermissionGroup {
        accountService.getById(accountId)
        permissionGroupService.getById(permissionGroupId)
        requireDomain(
            !accountPermissionGroupRepository.existsByAccountIdAndPermissionGroupId(accountId, permissionGroupId),
            "system.accountPermissionGroup.duplicate",
            accountId,
            permissionGroupId,
        )
        val accountPermissionGroup = AccountPermissionGroup(
            accountId = accountId,
            permissionGroupId = permissionGroupId,
        )
        return accountPermissionGroupRepository.save(accountPermissionGroup)
    }

    fun getById(id: Long): AccountPermissionGroup =
        accountPermissionGroupRepository.findById(id)
            ?: throw NoSuchElementException("system.accountPermissionGroup.notFound")

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }

    @Transactional
    fun deleteAllByAccountId(accountId: Long) {
        accountPermissionGroupRepository.findAllByAccountId(accountId).forEach { it.delete() }
    }

    @Transactional
    fun deleteAllByPermissionGroupId(permissionGroupId: Long) {
        accountPermissionGroupRepository.findAllByPermissionGroupId(permissionGroupId).forEach { it.delete() }
    }
}
