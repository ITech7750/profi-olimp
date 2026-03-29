package com.olymp.platform.starter.authmodel.port

import com.olymp.platform.starter.authmodel.model.PlatformUser

interface IdentityLookupPort {
    fun findUserByUsername(username: String): PlatformUser?
}

