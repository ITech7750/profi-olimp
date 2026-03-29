package com.olymp.platform.core.access.domain

import com.olymp.platform.starter.db.entity.BaseActorAuditEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "access_user")
class AppUserEntity(
    @Id
    @Column(name = "user_id", nullable = false)
    var userId: UUID = UUID.randomUUID(),
    @Column(name = "username", nullable = false)
    var username: String = "",
    @Column(name = "full_name", nullable = false)
    var fullName: String = "",
    @Column(name = "email", nullable = false)
    var email: String = "",
    @Column(name = "status", nullable = false)
    var status: String = "ACTIVE",
) : BaseActorAuditEntity()
