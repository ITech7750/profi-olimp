package com.olymp.platform.core.account.application

import com.olymp.platform.core.account.dto.AccountResponse
import com.olymp.platform.core.account.dto.AccountUpsertRequest
import com.olymp.platform.core.account.infrastructure.AccountJpaRepository
import com.olymp.platform.core.bank.infrastructure.BankJpaRepository
import com.olymp.platform.core.organization.domain.OrganizationEntity
import com.olymp.platform.core.organization.infrastructure.OrganizationJpaRepository
import com.olymp.platform.starter.crudjpa.repository.deleteRequired
import com.olymp.platform.starter.crudjpa.repository.existsOrConflict
import com.olymp.platform.starter.crudjpa.repository.getRequired
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.paging.PageQuery
import com.olymp.platform.starter.web.paging.toPageResponse
import com.olymp.platform.starter.web.paging.toPageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class AccountService(
    private val accountJpaRepository: AccountJpaRepository,
    private val bankJpaRepository: BankJpaRepository,
    private val organizationJpaRepository: OrganizationJpaRepository,
    private val accountMapper: AccountMapper,
) {

    @Transactional
    fun create(request: AccountUpsertRequest): AccountResponse {
        val normalizedAccountNumber = request.accountNumber.trim()
        existsOrConflict(
            exists = accountJpaRepository.existsByAccountNumber(normalizedAccountNumber),
            message = "Счет с номером $normalizedAccountNumber уже существует",
            details = mapOf("accountNumber" to normalizedAccountNumber),
        )

        return accountMapper.toResponse(
            accountJpaRepository.save(
                accountMapper.toNewEntity(
                    request = request,
                    bank = bankJpaRepository.getRequired(request.bankId, "Bank"),
                    organization = resolveOrganization(request.organizationId),
                ),
            ),
        )
    }

    @Transactional(readOnly = true)
    fun list(pageQuery: PageQuery): PageResponse<AccountResponse> = accountJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(accountMapper::toResponse)

    @Transactional(readOnly = true)
    fun get(accountId: UUID): AccountResponse = accountMapper.toResponse(
        accountJpaRepository.getRequired(accountId, "Account"),
    )

    @Transactional
    fun update(
        accountId: UUID,
        request: AccountUpsertRequest,
    ): AccountResponse {
        val current = accountJpaRepository.getRequired(accountId, "Account")
        val normalizedAccountNumber = request.accountNumber.trim()
        existsOrConflict(
            exists = accountJpaRepository.existsByAccountNumberAndAccountIdNot(normalizedAccountNumber, accountId),
            message = "Счет с номером $normalizedAccountNumber уже существует",
            details = mapOf("accountNumber" to normalizedAccountNumber),
        )

        return accountMapper.toResponse(
            accountJpaRepository.save(
                accountMapper.applyUpdate(
                    request = request,
                    target = current,
                    bank = bankJpaRepository.getRequired(request.bankId, "Bank"),
                    organization = resolveOrganization(request.organizationId),
                ),
            ),
        )
    }

    @Transactional
    fun delete(accountId: UUID) {
        accountJpaRepository.deleteRequired(accountId, "Account")
    }

    private fun resolveOrganization(organizationId: UUID?): OrganizationEntity? = organizationId
        ?.let { organizationJpaRepository.getRequired(it, "Organization") }
}
