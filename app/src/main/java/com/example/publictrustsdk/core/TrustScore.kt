package com.example.publictrustsdk.core

data class TrustScore(
    val score: Float,              // 0.0 – 1.0
    val stability: Float,          // how consistent user is
    val drift: Float,              // deviation from baseline
    val confidence: Float,         // how sure we are
    val timestamp: Long
)
