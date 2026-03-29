package com.olymp.platform.starter.authmodel.model

data class PlatformUser(
    val userId: String,
    val username: String,
    val passwordHash: String,
    val roles: Set<String>,
    val permissions: Set<String> = emptySet(),
    val memberships: Set<Membership> = emptySet(),
    val status: UserStatus = UserStatus.ACTIVE,
)

