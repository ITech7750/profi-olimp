package com.olymp.platform.starter.web.request

import org.springframework.stereotype.Component

@Component
class CurrentRequestContextProvider {
    fun getCurrentContext(): RequestContext? = RequestContextHolder.get()
}

