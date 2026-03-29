package com.olymp.platform.starter.cqrs.command

import kotlin.reflect.KClass

interface CommandHandler<C : Command<R>, R> {
    fun supports(): KClass<C>
    fun handle(command: C): R
}

