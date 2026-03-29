package com.olymp.platform.contracts.core.server

import com.olymp.platform.contracts.common.model.BaseApiResponse
import com.olymp.platform.contracts.common.model.PageQuery
import com.olymp.platform.contracts.common.model.PageResponse
import com.olymp.platform.contracts.core.model.BookingCreateRequest
import com.olymp.platform.contracts.core.model.BookingResponse
import com.olymp.platform.contracts.core.model.BookingSummaryResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import java.util.UUID

@RequestMapping("/api/core/bookings")
@Tag(name = "Booking API", description = "API бронирований и модели чтения")
interface BookingApiContract {

    @PostMapping
    @Operation(summary = "Создать бронирование")
    fun createBooking(
        @Valid @RequestBody request: BookingCreateRequest,
    ): BaseApiResponse<BookingResponse>

    @GetMapping("/{bookingId}")
    @Operation(summary = "Получить бронирование")
    fun getBooking(
        @PathVariable bookingId: UUID,
    ): BaseApiResponse<BookingResponse>

    @GetMapping("/read-models/{bookingId}")
    @Operation(summary = "Получить проекцию бронирования")
    fun getBookingSummary(
        @PathVariable bookingId: UUID,
    ): BaseApiResponse<BookingSummaryResponse>

    @GetMapping("/read-models")
    @Operation(summary = "Получить список проекций бронирований")
    fun listBookingSummaries(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<BookingSummaryResponse>>
}
