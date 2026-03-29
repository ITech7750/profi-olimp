package com.olymp.platform.starter.mapping.support

object CollectionMappingSupport {
    @JvmStatic
    fun sortStrings(values: Iterable<String>): List<String> = values.toList().sorted()
}
