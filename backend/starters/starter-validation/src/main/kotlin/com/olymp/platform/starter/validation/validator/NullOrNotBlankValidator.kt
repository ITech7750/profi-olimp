package com.olymp.platform.starter.validation.validator

import com.olymp.platform.starter.validation.annotation.NullOrNotBlank
import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext

class NullOrNotBlankValidator : ConstraintValidator<NullOrNotBlank, String> {
    override fun isValid(
        value: String?,
        context: ConstraintValidatorContext,
    ): Boolean = value == null || value.isNotBlank()
}
