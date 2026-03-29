package com.olymp.platform.contracts.core.server

import com.olymp.platform.contracts.common.model.BaseApiResponse
import com.olymp.platform.contracts.common.model.PageQuery
import com.olymp.platform.contracts.common.model.PageResponse
import com.olymp.platform.contracts.core.model.VenueCreateRequest
import com.olymp.platform.contracts.core.model.VenueResponse
import com.olymp.platform.contracts.core.model.VenueUpdateRequest
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import java.util.UUID

@RequestMapping("/api/core/venues")
@Tag(name = "Venue API", description = "API площадок и мест")
interface VenueApiContract {

    @PostMapping
    @Operation(summary = "Создать площадку")
    fun createVenue(
        @Valid @RequestBody request: VenueCreateRequest,
    ): BaseApiResponse<VenueResponse>

    @GetMapping("/{venueId}")
    @Operation(summary = "Получить площадку")
    fun getVenue(
        @PathVariable venueId: UUID,
    ): BaseApiResponse<VenueResponse>

    @GetMapping
    @Operation(summary = "Получить список площадок")
    fun listVenues(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<VenueResponse>>

    @PutMapping("/{venueId}")
    @Operation(summary = "Обновить площадку")
    fun updateVenue(
        @PathVariable venueId: UUID,
        @Valid @RequestBody request: VenueUpdateRequest,
    ): BaseApiResponse<VenueResponse>
}
