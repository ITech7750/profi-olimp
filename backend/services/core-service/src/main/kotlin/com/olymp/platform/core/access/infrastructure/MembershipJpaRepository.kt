package com.olymp.platform.core.access.infrastructure

import com.olymp.platform.core.access.domain.MembershipEntity
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.Optional
import java.util.UUID

interface MembershipJpaRepository : JpaRepository<MembershipEntity, UUID> {
    @EntityGraph(attributePaths = ["user", "role", "organization", "location", "permissions"])
    @Query("select m from MembershipEntity m where m.membershipId = :membershipId")
    fun findDetailedByMembershipId(@Param("membershipId") membershipId: UUID): Optional<MembershipEntity>

    @EntityGraph(attributePaths = ["user", "role", "organization", "location", "permissions"])
    override fun findAll(): List<MembershipEntity>
}
