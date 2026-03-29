package com.olymp.platform.starter.mapping.support

import org.mapstruct.Named
import org.springframework.stereotype.Component
import java.time.Instant
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.util.UUID

@Component
class CommonTypeConverters {
    @Named("uuidToString")
    fun uuidToString(value: UUID?): String? = value?.toString()

    @Named("stringToUuid")
    fun stringToUuid(value: String?): UUID? = value
        ?.takeIf(String::isNotBlank)
        ?.let(UUID::fromString)

    @Named("instantToOffsetDateTime")
    fun instantToOffsetDateTime(value: Instant?): OffsetDateTime? = value?.atOffset(ZoneOffset.UTC)

    @Named("offsetDateTimeToInstant")
    fun offsetDateTimeToInstant(value: OffsetDateTime?): Instant? = value?.toInstant()
}
