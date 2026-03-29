package com.olymp.platform.core.location.infrastructure

import com.olymp.platform.core.location.domain.LocationEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface LocationJpaRepository : JpaRepository<LocationEntity, UUID>
