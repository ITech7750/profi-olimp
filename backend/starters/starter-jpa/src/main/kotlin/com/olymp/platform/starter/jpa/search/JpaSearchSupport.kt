package com.olymp.platform.starter.jpa.search

import org.springframework.data.domain.Page
import org.springframework.data.jpa.domain.Specification
import org.springframework.data.jpa.repository.JpaSpecificationExecutor

fun <E> JpaSpecificationExecutor<E>.findByQuery(
    specification: Specification<E>,
    query: ListSearchQuery,
    allowedSortProperties: Set<String> = emptySet(),
    defaultSortProperty: String = "createdAt",
): Page<E> = findAll(
    specification,
    query.toPageable(
        allowedSortProperties = allowedSortProperties,
        defaultSortProperty = defaultSortProperty,
    ),
)
