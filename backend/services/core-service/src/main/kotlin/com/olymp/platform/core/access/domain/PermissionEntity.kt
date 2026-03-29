package com.olymp.platform.core.access.domain

import com.olymp.platform.starter.db.entity.BaseActorAuditEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "access_permission")
class PermissionEntity(
    @Id
    @Column(name = "permission_id", nullable = false)
    var permissionId: UUID = UUID.randomUUID(),
    @Column(name = "code", nullable = false)
    var code: String = "",
    @Column(name = "name", nullable = false)
    var name: String = "",
    @Column(name = "status", nullable = false)
    var status: String = "ACTIVE",
) : BaseActorAuditEntity()
