package com.example.publictrustsdk.features

import com.example.publictrustsdk.storage.TrustStore

internal object RhythmFeature {

    fun compute(store: TrustStore): Float {
        val session = store.snapshotSession()
        val activity = session.taps + (session.scroll / 100)
        return (activity / 100f).coerceIn(0f, 1f)
    }
}
