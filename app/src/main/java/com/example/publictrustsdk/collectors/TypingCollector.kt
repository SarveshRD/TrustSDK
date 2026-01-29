package com.example.publictrustsdk.collectors

import com.example.publictrustsdk.storage.TrustStore

internal class TypingCollector(
    private val store: TrustStore
) : Collector {

    private var lastKeyTime: Long = 0

    override fun start() {}
    override fun stop() {}

    fun onKeyPress(now: Long = System.currentTimeMillis()) {
        if (lastKeyTime != 0L) {
            val interval = now - lastKeyTime
            store.recordKeyInterval(interval)
        }
        lastKeyTime = now
    }
}
