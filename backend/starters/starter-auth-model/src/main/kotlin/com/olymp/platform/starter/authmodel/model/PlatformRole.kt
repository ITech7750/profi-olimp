package com.olymp.platform.starter.authmodel.model

data class PlatformRole(
    val code: String,
    val permissions: Set<PlatformPermission> = emptySet(),
)

