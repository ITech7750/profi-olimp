package com.olymp.platform.core.bank.infrastructure

import com.olymp.platform.core.bank.domain.BankEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface BankJpaRepository : JpaRepository<BankEntity, UUID> {
    fun existsByCodeIgnoreCase(code: String): Boolean

    fun existsByCodeIgnoreCaseAndBankIdNot(
        code: String,
        bankId: UUID,
    ): Boolean
}
