package com.olymp.platform.contracts.core.server

import com.olymp.platform.contracts.common.model.BaseApiResponse
import com.olymp.platform.contracts.common.model.PageQuery
import com.olymp.platform.contracts.common.model.PageResponse
import com.olymp.platform.contracts.core.model.EventCreateRequest
import com.olymp.platform.contracts.core.model.EventResponse
import com.olymp.platform.contracts.core.model.EventUpdateRequest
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

@RequestMapping("/api/core/events")
@Tag(name = "Event API", description = "API событий")
interface EventApiContract {

    @PostMapping
    @Operation(summary = "Создать событие")
    fun createEvent(
        @Valid @RequestBody request: EventCreateRequest,
    ): BaseApiResponse<EventResponse>

    @GetMapping("/{eventId}")
    @Operation(summary = "Получить событие")
    fun getEvent(
        @PathVariable eventId: UUID,
    ): BaseApiResponse<EventResponse>

    @GetMapping
    @Operation(summary = "Получить список событий")
    fun listEvents(
        @Valid pageQuery: PageQuery,
    ): BaseApiResponse<PageResponse<EventResponse>>

    @PutMapping("/{eventId}")
    @Operation(summary = "Обновить событие")
    fun updateEvent(
        @PathVariable eventId: UUID,
        @Valid @RequestBody request: EventUpdateRequest,
    ): BaseApiResponse<EventResponse>
}
