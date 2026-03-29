package com.olymp.platform.core

import com.olymp.platform.starter.test.AbstractPostgresIntegrationTest
import com.olymp.platform.starter.test.ObjectMapperSupport
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ActiveProfiles

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
abstract class CoreServiceIntegrationTest : AbstractPostgresIntegrationTest() {
    protected val objectMapper = ObjectMapperSupport.defaultObjectMapper()
}

