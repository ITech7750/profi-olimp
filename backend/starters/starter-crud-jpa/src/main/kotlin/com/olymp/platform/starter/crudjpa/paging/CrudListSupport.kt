package com.olymp.platform.starter.crudjpa.paging

import com.olymp.platform.starter.jpa.sorting.SortSupport
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import java.time.OffsetDateTime

data class CrudListQuery(
    val page: Int = 0,
    val size: Int = 20,
    val sort: String = "createdAt,DESC",
    val search: String? = null,
    val from: OffsetDateTime? = null,
    val to: OffsetDateTime? = null,
)

data class DateRangeFilter<T : Comparable<T>>(
    val from: T?,
    val to: T?,
)

fun CrudListQuery.toPageable(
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

fun CrudListQuery.normalizedSearch(): String? = search
    ?.trim()
    ?.takeIf(String::isNotBlank)

fun CrudListQuery.toDateRangeFilter(): DateRangeFilter<OffsetDateTime> = DateRangeFilter(from = from, to = to)
