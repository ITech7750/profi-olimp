package com.olymp.platform.starter.cqrs.query

import org.springframework.stereotype.Component

@Component
class QueryBus(
    private val handlers: List<QueryHandler<*, *>>,
) {

    @Suppress("UNCHECKED_CAST")
    fun <Q : Query<R>, R> execute(query: Q): R {
        val handler = handlers.firstOrNull { it.supports() == query::class }
            ?: error("No query handler registered for ${query::class.qualifiedName}")

        return (handler as QueryHandler<Q, R>).handle(query)
    }
}

