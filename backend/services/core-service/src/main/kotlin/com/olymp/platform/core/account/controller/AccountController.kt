package com.olymp.platform.core.account.controller

import com.olymp.platform.core.account.application.AccountService
import com.olymp.platform.core.account.dto.AccountResponse
import com.olymp.platform.core.account.dto.AccountUpsertRequest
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
@RequestMapping("/api/core/accounts")
class AccountController(
    private val accountService: AccountService,
) {

    @GetMapping
    fun listAccounts(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<AccountResponse>> = BaseApiResponse.success(
        accountService.list(pageQuery),
    )

    @PostMapping
    fun createAccount(
        @Valid @RequestBody request: AccountUpsertRequest,
    ): BaseApiResponse<AccountResponse> = BaseApiResponse.success(
        accountService.create(request),
    )

    @GetMapping("/{accountId}")
    fun getAccount(
        @PathVariable accountId: UUID,
    ): BaseApiResponse<AccountResponse> = BaseApiResponse.success(
        accountService.get(accountId),
    )

    @PutMapping("/{accountId}")
    fun updateAccount(
        @PathVariable accountId: UUID,
        @Valid @RequestBody request: AccountUpsertRequest,
    ): BaseApiResponse<AccountResponse> = BaseApiResponse.success(
        accountService.update(accountId, request),
    )

    @DeleteMapping("/{accountId}")
    fun deleteAccount(
        @PathVariable accountId: UUID,
    ): BaseApiResponse<Unit> {
        accountService.delete(accountId)
        return BaseApiResponse.success(Unit)
    }
}
