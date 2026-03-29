package com.olymp.platform.starter.jpa.search

import com.olymp.platform.starter.jpa.sorting.SortSupport
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort

data class ListSearchQuery(
    val page: Int = 0,
    val size: Int = 20,
    val sort: String = "createdAt,DESC",
)

fun ListSearchQuery.toPageable(
    allowedSortProperties: Set<String> = emptySet(),
    defaultSortProperty: String = "createdAt",
    defaultSortDirection: Sort.Direction = Sort.Direction.DESC,
): Pageable = PageRequest.of(
    page.coerceAtLeast(0),
    size.coerceIn(1, 100),
    SortSupport.parseSort(
        rawSort = sort,
        allowedProperties = allowedSortProperties,
        defaultProperty = defaultSortProperty,
        defaultDirection = defaultSortDirection,
    ),
)
