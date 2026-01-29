package com.example.publictrustsdk.collectors

import android.util.Log
import com.example.publictrustsdk.storage.TrustStore

internal class  InteractionCollector(
    private val store: TrustStore
) : Collector {

    override fun start() {
        Log.d("TrustSdk", "InteractionCollector started")
    }

    override fun stop() {
        Log.d("TrustSdk", "InteractionCollector stopped")
    }

    fun onTap() {
        store.recordTap()
    }

    fun onScroll(distance: Int) {
        store.recordScroll(distance)
    }
}
