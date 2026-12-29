package com.example.systeminitbackend.system.domain.layer1.accountrole

import com.example.systeminitbackend.system.domain.layer0.account.AccountService
import com.example.systeminitbackend.system.domain.layer0.role.RoleService
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Slice
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class AccountRoleService(
    private val accountRoleRepository: AccountRoleRepository,
    private val accountService: AccountService,
    private val roleService: RoleService,
) {

    @Transactional
    fun create(
        accountId: Long,
        roleId: Long,
    ): AccountRole {
        accountService.getById(accountId)
        roleService.getById(roleId)
        require(!accountRoleRepository.existsByAccountIdAndRoleId(accountId, roleId)) {
            "이미 등록된 계정 역할입니다. accountId=$accountId, roleId=$roleId"
        }
        val accountRole = AccountRole(
            accountId = accountId,
            roleId = roleId,
        )
        return accountRoleRepository.save(accountRole)
    }

    fun getById(id: Long): AccountRole =
        accountRoleRepository.findById(id)
            ?: throw NoSuchElementException("계정 역할을 찾을 수 없습니다. id=$id")

    fun getAll(pageable: Pageable): Slice<AccountRole> = accountRoleRepository.findAll(pageable)

    fun count(): Long = accountRoleRepository.count()

    @Transactional
    fun delete(id: Long) {
        getById(id).delete()
    }
}
