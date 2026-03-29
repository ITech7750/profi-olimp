package com.olymp.platform.starter.validation.annotation

import com.olymp.platform.starter.validation.validator.DateRangeValidator
import jakarta.validation.Constraint
import jakarta.validation.Payload
import kotlin.reflect.KClass

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [DateRangeValidator::class])
annotation class DateRange(
    val message: String = "Некорректный диапазон дат",
    val startField: String,
    val endField: String,
    val allowEqual: Boolean = true,
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = [],
)
