package com.olymp.platform.starter.web.error

import com.olymp.platform.starter.web.request.RequestIdHolder
import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.ConstraintViolationException
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.FieldError
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.OffsetDateTime

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ApplicationException::class)
    fun handleApplicationException(
        exception: ApplicationException,
        request: HttpServletRequest,
    ): ResponseEntity<ApiError> = ResponseEntity
        .status(exception.status)
        .body(errorBody(exception.errorCode, exception.message, request, exception.details))

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleMethodArgumentNotValid(
        exception: MethodArgumentNotValidException,
        request: HttpServletRequest,
    ): ResponseEntity<ApiError> {
        val details = exception.bindingResult
            .allErrors
            .filterIsInstance<FieldError>()
            .associate { it.field to (it.defaultMessage ?: "invalid") }

        return ResponseEntity
            .badRequest()
            .body(errorBody(ErrorCode.VALIDATION_ERROR, "Request validation failed", request, details))
    }

    @ExceptionHandler(ConstraintViolationException::class)
    fun handleConstraintViolation(
        exception: ConstraintViolationException,
        request: HttpServletRequest,
    ): ResponseEntity<ApiError> = ResponseEntity
        .badRequest()
        .body(
            errorBody(
                ErrorCode.VALIDATION_ERROR,
                "Request validation failed",
                request,
                mapOf("violations" to exception.constraintViolations.map { "${it.propertyPath}: ${it.message}" }),
            ),
        )

    @ExceptionHandler(DataIntegrityViolationException::class)
    fun handleDataIntegrityViolation(
        request: HttpServletRequest,
    ): ResponseEntity<ApiError> = ResponseEntity
        .status(HttpStatus.CONFLICT)
        .body(errorBody(ErrorCode.CONFLICT, "Requested operation violates database constraints", request))

    @ExceptionHandler(Exception::class)
    fun handleUnexpected(
        exception: Exception,
        request: HttpServletRequest,
    ): ResponseEntity<ApiError> = ResponseEntity
        .status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(errorBody(ErrorCode.INTERNAL_ERROR, exception.message ?: "Unexpected error", request))

    private fun errorBody(
        code: ErrorCode,
        message: String,
        request: HttpServletRequest,
        details: Map<String, Any?> = emptyMap(),
    ) = ApiError(
        timestamp = OffsetDateTime.now(),
        code = code,
        message = message,
        path = request.requestURI,
        requestId = RequestIdHolder.get(),
        details = details,
    )
}

