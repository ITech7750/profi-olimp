package com.olymp.platform.starter.validation.validator

import com.olymp.platform.starter.validation.annotation.DateRange
import com.olymp.platform.starter.validation.support.CrossFieldValidationSupport
import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext

class DateRangeValidator : ConstraintValidator<DateRange, Any> {
    private lateinit var startField: String
    private lateinit var endField: String
    private var allowEqual: Boolean = true

    override fun initialize(constraintAnnotation: DateRange) {
        startField = constraintAnnotation.startField
        endField = constraintAnnotation.endField
        allowEqual = constraintAnnotation.allowEqual
    }

    @Suppress("UNCHECKED_CAST")
    override fun isValid(
        value: Any?,
        context: ConstraintValidatorContext,
    ): Boolean {
        if (value == null) {
            return true
        }

        val startComparable = CrossFieldValidationSupport.readComparableField(value, startField) ?: return true
        val endComparable = CrossFieldValidationSupport.readComparableField(value, endField) ?: return true

        val compareResult = runCatching {
            (startComparable as Comparable<Any>).compareTo(endComparable)
        }.getOrElse {
            return false
        }

        return if (allowEqual) compareResult <= 0 else compareResult < 0
    }
}
