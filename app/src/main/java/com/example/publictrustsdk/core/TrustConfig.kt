package com.example.publictrustsdk.core

/**
 * Controls how trust is calculated.
 * This is NOT app config — this is trust philosophy.
 */
data class TrustConfig(

    /** Time window (days) to model behavioral baseline */
    val baselineWindowDays: Int = 14,

    /** Minimum sessions before trust is considered stable */
    val minSessionsForTrust: Int = 5,

    /** Weight of short-term behavior vs long-term */
    val shortTermWeight: Float = 0.4f,
    val longTermWeight: Float = 0.6f,

    /** How sensitive the engine is to sudden behavior change */
    val driftSensitivity: Float = 0.7f,

    /** Max trust decay per day without activity */
    val inactivityDecayPerDay: Float = 0.02f
)
