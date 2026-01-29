package com.example.publictrustsdk.features

internal object DriftFeature {

    fun compute(current: Float, baseline: Float): Float {
        return kotlin.math.abs(current - baseline).coerceIn(0f, 1f)
    }
}
