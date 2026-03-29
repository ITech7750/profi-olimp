package com.olymp.platform.starter.mapping.support

import org.mapstruct.Named
import org.springframework.stereotype.Component

@Component
class EnumMappingSupport {
    @Named("enumToString")
    fun enumToString(value: Enum<*>?): String? = value?.name

    fun <E : Enum<E>> stringToEnumIgnoreCase(
        raw: String?,
        enumClass: Class<E>,
    ): E? {
        val normalized = raw?.trim()?.uppercase() ?: return null
        return enumClass.enumConstants.firstOrNull { it.name == normalized }
    }
}
