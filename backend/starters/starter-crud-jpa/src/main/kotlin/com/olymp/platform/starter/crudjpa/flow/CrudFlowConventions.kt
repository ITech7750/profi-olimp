package com.olymp.platform.starter.crudjpa.flow

enum class CrudFlow {
    CREATE,
    GET,
    LIST,
    UPDATE,
    DELETE,
}

object CrudFlowConventions {
    fun notFoundMessage(
        entityName: String,
        id: Any?,
    ): String = "$entityName $id was not found"

    fun conflictMessage(
        entityName: String,
        field: String,
        value: Any?,
    ): String = "$entityName with $field=$value already exists"
}
