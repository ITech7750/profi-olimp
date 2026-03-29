package com.olymp.platform.core.bank.application

import com.olymp.platform.core.bank.domain.BankEntity
import com.olymp.platform.core.bank.dto.BankResponse
import com.olymp.platform.core.bank.dto.BankUpsertRequest
import org.springframework.stereotype.Component

@Component
class BankMapper {

    fun toNewEntity(request: BankUpsertRequest): BankEntity = BankEntity(
        name = request.name.trim(),
        code = request.code.trim().uppercase(),
        status = request.status.trim().uppercase(),
    )

    fun applyUpdate(
        request: BankUpsertRequest,
        target: BankEntity,
    ): BankEntity {
        target.name = request.name.trim()
        target.code = request.code.trim().uppercase()
        target.status = request.status.trim().uppercase()
        return target
    }

    fun toResponse(entity: BankEntity): BankResponse = BankResponse(
        bankId = entity.bankId,
        name = entity.name,
        code = entity.code,
        status = entity.status,
        createdAt = entity.createdAt,
        updatedAt = entity.updatedAt,
    )
}
