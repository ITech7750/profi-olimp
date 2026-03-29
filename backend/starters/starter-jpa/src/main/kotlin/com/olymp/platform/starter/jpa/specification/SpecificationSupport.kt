package com.olymp.platform.starter.jpa.specification

import org.springframework.data.jpa.domain.Specification
import jakarta.persistence.criteria.Path
import jakarta.persistence.criteria.Root
import java.time.OffsetDateTime

object SpecificationSupport {
    fun <T, V> equalsIfPresent(
        attribute: String,
        value: V?,
    ): Specification<T> = Specification { root, _, criteriaBuilder ->
        if (value == null) {
            criteriaBuilder.conjunction()
        } else {
            criteriaBuilder.equal(resolvePath<T, V>(root, attribute), value)
        }
    }

    fun <T> likeIgnoreCaseIfPresent(
        attribute: String,
        value: String?,
    ): Specification<T> = Specification { root, _, criteriaBuilder ->
        if (value.isNullOrBlank()) {
            criteriaBuilder.conjunction()
        } else {
            val path = resolvePath<T, String>(root, attribute).`as`(String::class.java)
            criteriaBuilder.like(criteriaBuilder.lower(path), "%${value.lowercase()}%")
        }
    }

    fun <T> startsWithIgnoreCaseIfPresent(
        attribute: String,
        value: String?,
    ): Specification<T> = Specification { root, _, criteriaBuilder ->
        if (value.isNullOrBlank()) {
            criteriaBuilder.conjunction()
        } else {
            val path = resolvePath<T, String>(root, attribute).`as`(String::class.java)
            criteriaBuilder.like(criteriaBuilder.lower(path), "${value.lowercase()}%")
        }
    }

    fun <T, E : Enum<E>> enumInIfPresent(
        attribute: String,
        values: Collection<E>?,
    ): Specification<T> = inIfPresent(attribute, values)

    fun <T> inIfPresent(
        attribute: String,
        values: Collection<*>?,
    ): Specification<T> = Specification { root, _, criteriaBuilder ->
        if (values.isNullOrEmpty()) {
            criteriaBuilder.conjunction()
        } else {
            resolvePath<T, Any>(root, attribute).`in`(values)
        }
    }

    fun <T, D : Comparable<D>> rangeIfPresent(
        attribute: String,
        from: D?,
        to: D?,
    ): Specification<T> = Specification { root, _, criteriaBuilder ->
        val path = resolvePath<T, D>(root, attribute)

        when {
            from != null && to != null -> criteriaBuilder.between(path, from, to)
            from != null -> criteriaBuilder.greaterThanOrEqualTo(path, from)
            to != null -> criteriaBuilder.lessThanOrEqualTo(path, to)
            else -> criteriaBuilder.conjunction()
        }
    }

    fun <T> dateRangeIfPresent(
        attribute: String,
        from: OffsetDateTime?,
        to: OffsetDateTime?,
    ): Specification<T> = rangeIfPresent(attribute, from, to)

    fun <T> containsAnyIgnoreCaseIfPresent(
        attribute: String,
        values: Collection<String>?,
    ): Specification<T> = Specification { root, _, criteriaBuilder ->
        val filteredValues = values
            ?.map(String::trim)
            ?.filter(String::isNotBlank)
            .orEmpty()

        if (filteredValues.isEmpty()) {
            criteriaBuilder.conjunction()
        } else {
            val path = resolvePath<T, String>(root, attribute).`as`(String::class.java)
            val predicates = filteredValues.map { value ->
                criteriaBuilder.like(criteriaBuilder.lower(path), "%${value.lowercase()}%")
            }
            criteriaBuilder.or(*predicates.toTypedArray())
        }
    }

    private fun <T, V> resolvePath(
        root: Root<T>,
        attribute: String,
    ): Path<V> = attribute.split(".")
        .fold(root as Path<*>) { path, segment -> path.get<Any>(segment) } as Path<V>
}
