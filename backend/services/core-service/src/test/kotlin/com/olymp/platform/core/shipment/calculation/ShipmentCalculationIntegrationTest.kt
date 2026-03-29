package com.olymp.platform.core.shipment.calculation

import com.olymp.platform.core.CoreServiceIntegrationTest
import org.hamcrest.Matchers.hasSize
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

class ShipmentCalculationIntegrationTest : CoreServiceIntegrationTest() {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Test
    fun `should calculate shipment options from seeded rules`() {
        val requestBody = """
            {
              "pipeId": "40000000-0000-0000-0000-000000000007",
              "requestedQuantity": 73
            }
        """.trimIndent()

        mockMvc.perform(
            post("/api/shipment/calculations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody),
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.data.requestedQuantity").value(73))
            .andExpect(jsonPath("$.data.options", hasSize<Any>(2)))
            .andExpect(jsonPath("$.data.options[0].transportCode").value("RAIL_WAGON"))
            .andExpect(jsonPath("$.data.options[0].requiredUnits").value(2))
            .andExpect(jsonPath("$.data.options[1].transportCode").value("TRUCK"))
            .andExpect(jsonPath("$.data.options[1].requiredUnits").value(4))
    }

    @Test
    fun `should list seeded pipe specifications`() {
        mockMvc.perform(
            get("/api/shipment/pipes")
                .queryParam("page", "0")
                .queryParam("size", "5")
                .queryParam("sort", "createdAt,DESC"),
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.data.items").isArray)
    }
}
