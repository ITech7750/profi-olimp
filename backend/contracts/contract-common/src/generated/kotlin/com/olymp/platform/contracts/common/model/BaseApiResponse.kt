package com.olymp.platform.contracts.common.model

data class BaseApiResponse<T>(
    val data: T? = null,
    val meta: Map<String, Any?> = emptyMap(),
) {
    companion object {
        fun <T> success(
            data: T,
            meta: Map<String, Any?> = emptyMap(),
        ): BaseApiResponse<T> = BaseApiResponse(data = data, meta = meta)
    }
}
