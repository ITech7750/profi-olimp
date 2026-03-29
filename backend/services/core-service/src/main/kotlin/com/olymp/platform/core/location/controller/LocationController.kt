package com.olymp.platform.core.location.controller

import com.olymp.platform.core.location.application.LocationService
import com.olymp.platform.core.location.dto.LocationResponse
import com.olymp.platform.core.location.dto.LocationUpsertRequest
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
@RequestMapping("/api/core/locations")
class LocationController(
    private val locationService: LocationService,
) {

    @GetMapping
    fun listLocations(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<LocationResponse>> = BaseApiResponse.success(
        locationService.list(pageQuery),
    )

    @PostMapping
    fun createLocation(
        @Valid @RequestBody request: LocationUpsertRequest,
    ): BaseApiResponse<LocationResponse> = BaseApiResponse.success(
        locationService.create(request),
    )

    @GetMapping("/{locationId}")
    fun getLocation(
        @PathVariable locationId: UUID,
    ): BaseApiResponse<LocationResponse> = BaseApiResponse.success(
        locationService.get(locationId),
    )

    @PutMapping("/{locationId}")
    fun updateLocation(
        @PathVariable locationId: UUID,
        @Valid @RequestBody request: LocationUpsertRequest,
    ): BaseApiResponse<LocationResponse> = BaseApiResponse.success(
        locationService.update(locationId, request),
    )

    @DeleteMapping("/{locationId}")
    fun deleteLocation(
        @PathVariable locationId: UUID,
    ): BaseApiResponse<Unit> {
        locationService.delete(locationId)
        return BaseApiResponse.success(Unit)
    }
}
