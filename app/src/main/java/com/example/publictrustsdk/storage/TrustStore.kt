package com.example.publictrustsdk.storage

import java.util.concurrent.ConcurrentLinkedQueue

internal object TrustStore {

    // Session-level
    private var tapCount = 0
    private var scrollDistance = 0
    private val keyIntervals = mutableListOf<Long>()


    // Daily history (rolling)
    private val dailyHistory = ConcurrentLinkedQueue<DailyVector>()

    fun recordTap() {
        tapCount++
    }

    fun recordScroll(distance: Int) {
        scrollDistance += kotlin.math.abs(distance)
    }

    fun recordKeyInterval(interval: Long) {
        keyIntervals.add(interval)
    }

    fun snapshotSession(): SessionVector {
        return SessionVector(
            taps = tapCount,
            scroll = scrollDistance,
            avgKeyInterval = keyIntervals.average().takeIf { !it.isNaN() } ?: 0.0
        )
    }

    fun resetSession() {
        tapCount = 0
        scrollDistance = 0
        keyIntervals.clear()
    }

    fun saveDaily(vector: DailyVector, retentionDays: Int) {
        dailyHistory.add(vector)

        // 🔥 retention logic (30 / 60 / 90 days)
        while (dailyHistory.size > retentionDays) {
            dailyHistory.poll()
        }
    }

    fun getHistory(): List<DailyVector> = dailyHistory.toList()
}

data class SessionVector(
    val taps: Int,
    val scroll: Int,
    val avgKeyInterval: Double
)

data class DailyVector(
    val timestamp: Long,
    val rhythm: Float,
    val stability: Float,
    val drift: Float
)