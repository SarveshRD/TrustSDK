package com.example.publictrustsdk.network

import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.Response
import org.json.JSONObject
import java.io.IOException


internal class TrustApiClient(
    private val endpoint: String,
    private val apiKey: String
) {
    private val client = OkHttpClient()

    fun upload(score: JSONObject) {
        val request = Request.Builder()
            .url("$endpoint/trust")
            .addHeader("Authorization", apiKey)
            .post(
                RequestBody.create(
                    "application/json".toMediaType(),
                    score.toString()
                )
            )
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {}
            override fun onResponse(call: Call, response: Response) {}
        })
    }
}