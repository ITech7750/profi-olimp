package com.olymp.platform.starter.security.current

import com.olymp.platform.starter.security.model.PlatformPrincipal
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component

@Component
class SecurityContextCurrentUserProvider : CurrentUserProvider {
    override fun getCurrentUser(): PlatformPrincipal? = SecurityContextHolder.getContext().authentication?.principal as? PlatformPrincipal
}

