package com.olymp.platform.core.openapi

import com.olymp.platform.core.CoreServiceIntegrationTest
import org.hamcrest.Matchers.containsString
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get

class SwaggerAvailabilityIntegrationTest : CoreServiceIntegrationTest() {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Test
    fun `should expose openapi document`() {
        mockMvc.get("/v3/api-docs")
            .andExpect {
                status { isOk() }
                content { string(containsString("/api/core/bookings")) }
            }
    }
}

