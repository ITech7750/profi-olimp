package com.olymp.platform.starter.validation.annotation

import com.olymp.platform.starter.validation.validator.AllowedValuesValidator
import jakarta.validation.Constraint
import jakarta.validation.Payload
import kotlin.reflect.KClass

@Target(
    AnnotationTarget.FIELD,
    AnnotationTarget.VALUE_PARAMETER,
    AnnotationTarget.PROPERTY_GETTER,
)
@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [AllowedValuesValidator::class])
annotation class AllowedValues(
    val values: Array<String>,
    val ignoreCase: Boolean = true,
    val nullable: Boolean = true,
    val message: String = "Недопустимое значение",
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = [],
)
