package com.olymp.platform.starter.validation.support

object CrossFieldValidationSupport {
    fun readFieldValue(
        target: Any,
        fieldName: String,
    ): Any? {
        val field = target.javaClass.declaredFields.firstOrNull { it.name == fieldName } ?: return null
        field.isAccessible = true
        return field.get(target)
    }

    fun readComparableField(
        target: Any,
        fieldName: String,
    ): Comparable<*>? = readFieldValue(target, fieldName) as? Comparable<*>
}
