package com.olymp.platform.starter.seedsupport.seed

import com.olymp.platform.starter.seedsupport.config.SeedMode

interface DataSeed {
    val key: String
    val mode: SeedMode
    val order: Int
        get() = 0

    fun seed()
}
