package com.olymp.platform.starter.db.config

import com.olymp.platform.starter.security.current.CurrentUserProvider
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.domain.AuditorAware
import org.springframework.data.jpa.repository.config.EnableJpaAuditing
import java.util.Optional

@Configuration
@EnableJpaAuditing
class JpaAuditConfiguration {

    @Bean
    fun auditorAware(
        currentUserProvider: CurrentUserProvider,
    ): AuditorAware<String> = AuditorAware {
        Optional.ofNullable(currentUserProvider.getCurrentUser()?.username ?: "system")
    }
}

