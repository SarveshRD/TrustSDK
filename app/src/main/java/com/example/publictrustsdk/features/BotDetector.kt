package com.example.publictrustsdk.features

import com.example.publictrustsdk.storage.TrustStore

internal object BotDetector {

    fun compute(store: TrustStore): Float {
        val session = store.snapshotSession()

        val taps = session.taps
        val scroll = session.scroll
        val avgKeyInterval = session.avgKeyInterval

        var botScore = 0f

        // High taps, low movement → automation
        if (taps > 50 && scroll < 50) botScore += 0.4f

        // Extremely regular typing → script
        if (avgKeyInterval in 90.0..110.0) botScore += 0.3f

        // Excessive activity
        if (taps > 120) botScore += 0.3f

        return botScore.coerceIn(0f, 1f)
    }
}