package com.example.publictrustsdk.api

import android.annotation.SuppressLint
import android.app.Application
import android.util.Log
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.example.publictrustsdk.core.TrustCore

object TrustSdk {

    data class Config(
        val apiKey: String,
        val endpoint: String,
        val appInstanceId: String
    )

    private var initialized = false

    private var currentUserId: String? = null
    @SuppressLint("StaticFieldLeak")
    private lateinit var trustCore: TrustCore

    fun init(
        application: Application,
        config: Config
    ) {
        if (initialized) return

        trustCore = TrustCore(
            context = application,
            userIdProvider = { currentUserId }
        )

        // 🔥 THIS IS THE ORCHESTRATION MOAT
        ProcessLifecycleOwner.get().lifecycle.addObserver(
            object : DefaultLifecycleObserver {
                override fun onStart(owner: LifecycleOwner) {
                    trustCore.onAppForegrounded()
                }
                override fun onStop(owner: LifecycleOwner) {
                    trustCore.onAppBackgrounded()
                }
            }
        )

        initialized = true
        Log.d("TrustSdk", "Initialized")
    }

    fun trackInteraction() {
        if (!initialized) return
        trustCore.onUserInteraction()
    }


    fun setUserId(userId: String?) {
        currentUserId = userId
        Log.d("TrustSdk", "UserId set: $userId")
    }

    fun trackTap() {
        trustCore.onTap()
    }

    fun trackScroll(distance: Int) {
        trustCore.onScroll(distance)
    }

    fun trackKeyInterval(interval: Long) {
        trustCore.onKey(interval)
    }


}