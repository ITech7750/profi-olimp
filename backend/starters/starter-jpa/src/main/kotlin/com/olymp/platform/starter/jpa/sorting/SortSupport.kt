package com.olymp.platform.starter.jpa.sorting

import org.springframework.data.domain.Sort

object SortSupport {
    fun parseSort(
        rawSort: String?,
        allowedProperties: Set<String> = emptySet(),
        defaultProperty: String = "createdAt",
        defaultDirection: Sort.Direction = Sort.Direction.DESC,
    ): Sort {
        val chunks = rawSort
            ?.split(";")
            ?.map(String::trim)
            ?.filter(String::isNotBlank)
            .orEmpty()

        if (chunks.isEmpty()) {
            return Sort.by(defaultDirection, defaultProperty)
        }

        val orders = chunks.mapNotNull { chunk ->
            val tokens = chunk.split(",").map(String::trim)
            val property = tokens.firstOrNull().orEmpty()

            if (property.isBlank()) {
                return@mapNotNull null
            }

            if (allowedProperties.isNotEmpty() && property !in allowedProperties) {
                return@mapNotNull null
            }

            val direction = tokens.getOrNull(1)
                ?.uppercase()
                ?.let { value -> runCatching { Sort.Direction.valueOf(value) }.getOrNull() }
                ?: defaultDirection

            Sort.Order(direction, property)
        }

        return if (orders.isEmpty()) {
            Sort.by(defaultDirection, defaultProperty)
        } else {
            Sort.by(orders)
        }
    }
}
