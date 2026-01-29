package com.example.publictrustsdk.core

import android.content.Context
import android.util.Log
import com.example.publictrustsdk.collectors.InteractionCollector
import com.example.publictrustsdk.collectors.TypingCollector
import com.example.publictrustsdk.features.BotDetector
import com.example.publictrustsdk.features.DriftFeature
import com.example.publictrustsdk.features.RhythmFeature
import com.example.publictrustsdk.features.StabilityFeature
import com.example.publictrustsdk.storage.DailyVector
import com.example.publictrustsdk.storage.TrustStore

internal class TrustCore(
    private val context: Context,
    private val userIdProvider: () -> String?
) {

    private val store = TrustStore
    private val interactionCollector = InteractionCollector(store)
    private val typingCollector = TypingCollector(store)

    private var baselineScore = 0.5f
    private val retentionDays = 30

    fun onAppForegrounded() {
        interactionCollector.start()
        typingCollector.start()
        Log.d("TrustSdk", "Session started")
    }


    fun onAppBackgrounded() {

        val rhythm = RhythmFeature.compute(store)
        val stability = StabilityFeature.compute(store)
        val drift = DriftFeature.compute(rhythm, baselineScore)

        val botScore = BotDetector.compute(store)

        val trustScore = TrustScoreCalculator.calculate(
            rhythm,
            stability,
            drift
        )

        baselineScore =
            (baselineScore * 0.8f) + (trustScore.score * 0.2f)

        store.saveDaily(
            DailyVector(
                timestamp = System.currentTimeMillis(),
                rhythm = rhythm,
                stability = stability,
                drift = drift
            ),
            retentionDays
        )

        // 🔥 FINAL SCORE ADJUSTMENT
        val finalScore =
            (trustScore.score * (1f - botScore)).coerceIn(0f, 1f)

        Log.d(
            "TrustSdk",
            "Trust score → base=${trustScore.score} " +
                    "final=$finalScore " +
                    "stability=${trustScore.stability} " +
                    "drift=${trustScore.drift} " +
                    "bot=$botScore " +
                    "confidence=${trustScore.confidence}"
        )

        store.resetSession()
    }
    fun onUserInteraction() {
        interactionCollector.onTap()
    }
    fun onTap() = interactionCollector.onTap()
    fun onScroll(distance: Int) = interactionCollector.onScroll(distance)
    fun onKey(interval: Long) = typingCollector.onKeyPress(interval)
}
