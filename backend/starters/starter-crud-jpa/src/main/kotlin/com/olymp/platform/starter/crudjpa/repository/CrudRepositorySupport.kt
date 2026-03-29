package com.olymp.platform.starter.crudjpa.repository

import com.olymp.platform.starter.web.error.ConflictException
import com.olymp.platform.starter.web.error.NotFoundException
import org.springframework.data.jpa.repository.JpaRepository

fun <E : Any, ID : Any> JpaRepository<E, ID>.findByIdOrThrow(
    id: ID,
    entityName: String = "Entity",
): E = findById(id).orElseThrow {
    NotFoundException("$entityName $id was not found")
}

fun <E : Any, ID : Any> JpaRepository<E, ID>.getRequired(
    id: ID,
    entityName: String = "Entity",
): E = findByIdOrThrow(id, entityName)

fun existsOrConflict(
    exists: Boolean,
    message: String,
    details: Map<String, Any?> = emptyMap(),
) {
    if (exists) {
        throw ConflictException(message, details)
    }
}

fun <E : Any, ID : Any> JpaRepository<E, ID>.existsOrConflict(
    id: ID,
    entityName: String = "Entity",
) {
    existsOrConflict(
        exists = existsById(id),
        message = "$entityName $id already exists",
        details = mapOf("id" to id),
    )
}

fun <E : Any, ID : Any> JpaRepository<E, ID>.deleteRequired(
    id: ID,
    entityName: String = "Entity",
) {
    val entity = findByIdOrThrow(id, entityName)
    delete(entity)
}
