package com.olymp.platform.starter.jpa.specification

import org.springframework.data.jpa.domain.Specification

object SpecificationComposer {
    fun <T> allOf(vararg specifications: Specification<T>): Specification<T> =
        allOf(specifications.asList())

    fun <T> allOf(specifications: Iterable<Specification<T>>): Specification<T> =
        specifications.fold(Specification.where<T>(null)) { acc, specification -> acc.and(specification) }

    fun <T> anyOf(vararg specifications: Specification<T>): Specification<T> =
        anyOf(specifications.asList())

    fun <T> anyOf(specifications: Iterable<Specification<T>>): Specification<T> =
        specifications.fold(Specification.where<T>(null)) { acc, specification -> acc.or(specification) }
}
