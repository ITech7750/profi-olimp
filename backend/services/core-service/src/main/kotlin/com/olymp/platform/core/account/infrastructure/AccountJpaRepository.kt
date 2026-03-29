package com.olymp.platform.core.account.infrastructure

import com.olymp.platform.core.account.domain.AccountEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface AccountJpaRepository : JpaRepository<AccountEntity, UUID> {
    fun existsByAccountNumber(accountNumber: String): Boolean

    fun existsByAccountNumberAndAccountIdNot(
        accountNumber: String,
        accountId: UUID,
    ): Boolean
}
