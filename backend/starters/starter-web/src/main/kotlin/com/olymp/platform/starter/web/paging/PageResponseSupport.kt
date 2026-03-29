package com.olymp.platform.starter.web.paging

import com.olymp.platform.starter.web.api.PageResponse
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort

fun PageQuery.toPageable(): Pageable {
    val sortTokens = sort.split(",").map(String::trim)
    val property = sortTokens.firstOrNull().orEmpty().ifBlank { "createdAt" }
    val direction = sortTokens.getOrNull(1)?.uppercase()?.let {
        runCatching { Sort.Direction.valueOf(it) }.getOrDefault(Sort.Direction.DESC)
    } ?: Sort.Direction.DESC

    return PageRequest.of(page, size, Sort.by(direction, property))
}

fun <T, R> Page<T>.toPageResponse(transform: (T) -> R): PageResponse<R> = PageResponse(
    items = content.map(transform),
    page = number,
    size = size,
    totalElements = totalElements,
    totalPages = totalPages,
)

