package com.olymp.platform.starter.jpa.repository

import org.springframework.data.jpa.repository.JpaRepository

fun <E : Any, ID : Any> JpaRepository<E, ID>.findByIdOrThrow(
    id: ID,
    exceptionSupplier: () -> RuntimeException,
): E = findById(id).orElseThrow(exceptionSupplier)

fun <E : Any, ID : Any> JpaRepository<E, ID>.getRequired(
    id: ID,
    exceptionSupplier: () -> RuntimeException,
): E = findByIdOrThrow(id, exceptionSupplier)

fun <E : Any, ID : Any> JpaRepository<E, ID>.deleteRequired(
    id: ID,
    exceptionSupplier: () -> RuntimeException,
) {
    val entity = findByIdOrThrow(id, exceptionSupplier)
    delete(entity)
}

fun existsOrThrow(
    exists: Boolean,
    exceptionSupplier: () -> RuntimeException,
) {
    if (exists) {
        throw exceptionSupplier()
    }
}
