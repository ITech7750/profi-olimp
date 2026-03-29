package com.olymp.platform.starter.locking.rowlevel

object RowLevelLockingPatterns {
    const val SELECT_FOR_UPDATE = "for update"
    const val SELECT_FOR_UPDATE_SKIP_LOCKED = "for update skip locked"
    const val SELECT_FOR_SHARE = "for share"

    fun appendForUpdate(query: String): String = "$query $SELECT_FOR_UPDATE"

    fun appendForUpdateSkipLocked(query: String): String = "$query $SELECT_FOR_UPDATE_SKIP_LOCKED"
}
