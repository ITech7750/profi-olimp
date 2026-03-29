package com.olymp.platform.core.bank.application

import com.olymp.platform.core.bank.dto.BankResponse
import com.olymp.platform.core.bank.dto.BankUpsertRequest
import com.olymp.platform.core.bank.infrastructure.BankJpaRepository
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
class BankService(
    private val bankJpaRepository: BankJpaRepository,
    private val bankMapper: BankMapper,
) {

    @Transactional
    fun create(request: BankUpsertRequest): BankResponse {
        val normalizedCode = request.code.trim().uppercase()
        existsOrConflict(
            exists = bankJpaRepository.existsByCodeIgnoreCase(normalizedCode),
            message = "Банк с кодом $normalizedCode уже существует",
            details = mapOf("code" to normalizedCode),
        )

        return bankMapper.toResponse(
            bankJpaRepository.save(bankMapper.toNewEntity(request)),
        )
    }

    @Transactional(readOnly = true)
    fun list(pageQuery: PageQuery): PageResponse<BankResponse> = bankJpaRepository
        .findAll(pageQuery.toPageable())
        .toPageResponse(bankMapper::toResponse)

    @Transactional(readOnly = true)
    fun get(bankId: UUID): BankResponse = bankMapper.toResponse(
        bankJpaRepository.getRequired(bankId, "Bank"),
    )

    @Transactional
    fun update(
        bankId: UUID,
        request: BankUpsertRequest,
    ): BankResponse {
        val current = bankJpaRepository.getRequired(bankId, "Bank")
        val normalizedCode = request.code.trim().uppercase()
        existsOrConflict(
            exists = bankJpaRepository.existsByCodeIgnoreCaseAndBankIdNot(normalizedCode, bankId),
            message = "Банк с кодом $normalizedCode уже существует",
            details = mapOf("code" to normalizedCode),
        )

        return bankMapper.toResponse(
            bankJpaRepository.save(bankMapper.applyUpdate(request, current)),
        )
    }

    @Transactional
    fun delete(bankId: UUID) {
        bankJpaRepository.deleteRequired(bankId, "Bank")
    }
}
