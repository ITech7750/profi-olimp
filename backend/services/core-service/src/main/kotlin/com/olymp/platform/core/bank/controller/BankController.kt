package com.olymp.platform.core.bank.controller

import com.olymp.platform.core.bank.application.BankService
import com.olymp.platform.core.bank.dto.BankResponse
import com.olymp.platform.core.bank.dto.BankUpsertRequest
import com.olymp.platform.starter.web.api.BaseApiResponse
import com.olymp.platform.starter.web.api.PageResponse
import com.olymp.platform.starter.web.paging.PageQuery
import jakarta.validation.Valid
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@Validated
@RestController
@RequestMapping("/api/core/banks")
class BankController(
    private val bankService: BankService,
) {

    @GetMapping
    fun listBanks(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<BankResponse>> = BaseApiResponse.success(
        bankService.list(pageQuery),
    )

    @PostMapping
    fun createBank(
        @Valid @RequestBody request: BankUpsertRequest,
    ): BaseApiResponse<BankResponse> = BaseApiResponse.success(
        bankService.create(request),
    )

    @GetMapping("/{bankId}")
    fun getBank(
        @PathVariable bankId: UUID,
    ): BaseApiResponse<BankResponse> = BaseApiResponse.success(
        bankService.get(bankId),
    )

    @PutMapping("/{bankId}")
    fun updateBank(
        @PathVariable bankId: UUID,
        @Valid @RequestBody request: BankUpsertRequest,
    ): BaseApiResponse<BankResponse> = BaseApiResponse.success(
        bankService.update(bankId, request),
    )

    @DeleteMapping("/{bankId}")
    fun deleteBank(
        @PathVariable bankId: UUID,
    ): BaseApiResponse<Unit> {
        bankService.delete(bankId)
        return BaseApiResponse.success(Unit)
    }
}
