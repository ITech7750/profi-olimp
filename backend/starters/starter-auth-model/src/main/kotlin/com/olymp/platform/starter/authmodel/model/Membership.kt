package com.olymp.platform.starter.authmodel.model

data class Membership(
    val organization: Organization,
    val roles: Set<PlatformRole> = emptySet(),
)

