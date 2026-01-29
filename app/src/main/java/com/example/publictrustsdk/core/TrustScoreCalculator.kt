package com.example.publictrustsdk.core

internal object TrustScoreCalculator {

    fun calculate(rhythm: Float,
                  stability: Float,
                  drift: Float): TrustScore {


        // Core trust formula (simple but real)
        val rawScore : Float = (0.5f * rhythm + 0.4f * stability + 0.1f * (1f - drift))

        val score : Float = rawScore.coerceIn(0f, 1f)

        // Confidence grows as we collect more signals (v0 heuristic)
        val confidence : Float = ((rhythm + stability) / 2f).coerceIn(0.3f, 0.95f)

        return TrustScore(
            score = score,
            stability = stability,
            drift = drift,
            confidence = confidence,
            timestamp = System.currentTimeMillis()
        )
    }
}
