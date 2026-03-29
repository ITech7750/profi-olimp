package com.olymp.platform.starter.web.request

object RequestIdHolder {
    fun set(requestId: String) {
        RequestContextHolder.set(
            (RequestContextHolder.get() ?: RequestContext()).copy(requestId = requestId),
        )
    }

    fun get(): String? = RequestContextHolder.get()?.requestId

    fun clear() {
        RequestContextHolder.clear()
    }
}
