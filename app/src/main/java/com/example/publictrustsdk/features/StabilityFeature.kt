package com.example.publictrustsdk.features

import com.example.publictrustsdk.storage.TrustStore

internal object StabilityFeature {

    fun compute(store: TrustStore): Float {
        val avgInterval = store.snapshotSession().avgKeyInterval.toFloat()
        return (1f - (avgInterval / 500f)).coerceIn(0f, 1f)
    }
}
