package com.olymp.platform.core.account.application

import com.olymp.platform.core.account.domain.AccountEntity
import com.olymp.platform.core.account.dto.AccountResponse
import com.olymp.platform.core.account.dto.AccountUpsertRequest
import com.olymp.platform.core.bank.domain.BankEntity
import com.olymp.platform.core.organization.domain.OrganizationEntity
import org.springframework.stereotype.Component

@Component
class AccountMapper {

    fun toNewEntity(
        request: AccountUpsertRequest,
        bank: BankEntity,
        organization: OrganizationEntity?,
    ): AccountEntity = AccountEntity(
        bank = bank,
        organization = organization,
        accountNumber = request.accountNumber.trim(),
        ownerName = request.ownerName.trim(),
        status = request.status.trim().uppercase(),
    )

    fun applyUpdate(
        request: AccountUpsertRequest,
        target: AccountEntity,
        bank: BankEntity,
        organization: OrganizationEntity?,
    ): AccountEntity {
        target.bank = bank
        target.organization = organization
        target.accountNumber = request.accountNumber.trim()
        target.ownerName = request.ownerName.trim()
        target.status = request.status.trim().uppercase()
        return target
    }

    fun toResponse(entity: AccountEntity): AccountResponse = AccountResponse(
        accountId = entity.accountId,
        bankId = requireNotNull(entity.bank).bankId,
        bankName = requireNotNull(entity.bank).name,
        organizationId = entity.organization?.organizationId,
        organizationName = entity.organization?.name,
        accountNumber = entity.accountNumber,
        ownerName = entity.ownerName,
        status = entity.status,
        createdAt = entity.createdAt,
        updatedAt = entity.updatedAt,
    )
}
