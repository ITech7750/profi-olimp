package com.olymp.platform.starter.web.request

object RequestContextHolder {
    private val requestContextThreadLocal = ThreadLocal<RequestContext>()

    fun set(requestContext: RequestContext) {
        requestContextThreadLocal.set(requestContext)
    }

    fun get(): RequestContext? = requestContextThreadLocal.get()

    fun clear() {
        requestContextThreadLocal.remove()
    }
}

