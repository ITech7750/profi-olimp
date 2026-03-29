package com.olymp.platform.starter.web.error

import org.springframework.http.HttpStatus

open class ApplicationException(
    val errorCode: ErrorCode,
    override val message: String,
    val status: HttpStatus,
    val details: Map<String, Any?> = emptyMap(),
) : RuntimeException(message)

class BadRequestException(
    message: String,
    details: Map<String, Any?> = emptyMap(),
) : ApplicationException(ErrorCode.BAD_REQUEST, message, HttpStatus.BAD_REQUEST, details)

class ValidationException(
    message: String,
    details: Map<String, Any?> = emptyMap(),
) : ApplicationException(ErrorCode.VALIDATION_ERROR, message, HttpStatus.BAD_REQUEST, details)

class UnauthorizedException(
    message: String,
    details: Map<String, Any?> = emptyMap(),
) : ApplicationException(ErrorCode.UNAUTHORIZED, message, HttpStatus.UNAUTHORIZED, details)

class ForbiddenException(
    message: String,
    details: Map<String, Any?> = emptyMap(),
) : ApplicationException(ErrorCode.FORBIDDEN, message, HttpStatus.FORBIDDEN, details)

class NotFoundException(
    message: String,
    details: Map<String, Any?> = emptyMap(),
) : ApplicationException(ErrorCode.NOT_FOUND, message, HttpStatus.NOT_FOUND, details)

class ConflictException(
    message: String,
    details: Map<String, Any?> = emptyMap(),
) : ApplicationException(ErrorCode.CONFLICT, message, HttpStatus.CONFLICT, details)

