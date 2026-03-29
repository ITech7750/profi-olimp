package com.olymp.platform.starter.authmodel.model

data class Organization(
    val organizationId: String,
    val name: String,
    val status: OrganizationStatus = OrganizationStatus.ACTIVE,
)

