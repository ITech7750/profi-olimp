package com.olymp.platform.contracts.common.model

import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min

data class PageQuery(
    @field:Min(0)
    val page: Int = 0,
    @field:Min(1)
    @field:Max(100)
    val size: Int = 20,
    val sort: String = "createdAt,DESC",
)
