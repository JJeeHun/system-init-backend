package com.example.systeminitbackend.system.domain.layer1.accountpermission

import com.example.systeminitbackend.system.domain.common.requireDomain
import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import com.example.systeminitbackend.system.domain.layer0.permission.PermissionService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class AccountPermissionService(
    private val accountPermissionRepository: AccountPermissionRepository,
    private val accountService: AccountService,
    private val permissionService: PermissionService,
) {

    @Transactional
    fun create(
        accountId: Long,
        permissionId: Long,
    ): AccountPermission {
        accountService.getById(accountId)
        permissionService.getById(permissionId)
        requireDomain(
            !accountPermissionRepository.existsByAccountIdAndPermissionId(accountId, permissionId),
            "system.accountPermission.duplicate",
            accountId,
            permissionId,
        )
        val accountPermission = AccountPermission(
            accountId = accountId,
            permissionId = permissionId,
        )
        return accountPermissionRepository.save(accountPermission)
    }

    fun getById(id: Long): AccountPermission =
        accountPermissionRepository.findById(id)
            ?: throw NoSuchElementException("system.accountPermission.notFound")

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }
}
