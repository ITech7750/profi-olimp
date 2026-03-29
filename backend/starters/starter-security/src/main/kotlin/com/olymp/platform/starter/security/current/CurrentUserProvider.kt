package com.olymp.platform.starter.security.current

import com.olymp.platform.starter.security.model.PlatformPrincipal

interface CurrentUserProvider {
    fun getCurrentUser(): PlatformPrincipal?
}

