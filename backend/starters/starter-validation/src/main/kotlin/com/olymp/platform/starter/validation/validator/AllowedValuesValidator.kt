package com.olymp.platform.starter.validation.validator

import com.olymp.platform.starter.validation.annotation.AllowedValues
import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext

class AllowedValuesValidator : ConstraintValidator<AllowedValues, Any> {
    private var allowedValues: Set<String> = emptySet()
    private var ignoreCase: Boolean = true
    private var nullable: Boolean = true

    override fun initialize(constraintAnnotation: AllowedValues) {
        ignoreCase = constraintAnnotation.ignoreCase
        nullable = constraintAnnotation.nullable

        allowedValues = if (ignoreCase) {
            constraintAnnotation.values.map { it.uppercase() }.toSet()
        } else {
            constraintAnnotation.values.toSet()
        }
    }

    override fun isValid(
        value: Any?,
        context: ConstraintValidatorContext,
    ): Boolean {
        if (value == null) {
            return nullable
        }

        val candidate = when (value) {
            is Enum<*> -> value.name
            else -> value.toString()
        }

        val normalized = if (ignoreCase) candidate.uppercase() else candidate
        return normalized in allowedValues
    }
}
