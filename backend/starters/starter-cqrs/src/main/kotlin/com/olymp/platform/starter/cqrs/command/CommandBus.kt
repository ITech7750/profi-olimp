package com.olymp.platform.starter.cqrs.command

import org.springframework.stereotype.Component

@Component
class CommandBus(
    private val handlers: List<CommandHandler<*, *>>,
) {

    @Suppress("UNCHECKED_CAST")
    fun <C : Command<R>, R> execute(command: C): R {
        val handler = handlers.firstOrNull { it.supports() == command::class }
            ?: error("No command handler registered for ${command::class.qualifiedName}")

        return (handler as CommandHandler<C, R>).handle(command)
    }
}

