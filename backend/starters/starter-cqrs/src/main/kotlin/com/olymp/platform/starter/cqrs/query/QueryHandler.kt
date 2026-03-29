package com.olymp.platform.starter.cqrs.query

import kotlin.reflect.KClass

interface QueryHandler<Q : Query<R>, R> {
    fun supports(): KClass<Q>
    fun handle(query: Q): R
}

