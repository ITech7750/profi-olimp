package com.olymp.platform.starter.logging

import org.slf4j.Logger
import org.slf4j.LoggerFactory

interface LoggingSupport {
    val log: Logger
        get() = LoggerFactory.getLogger(javaClass)
}

