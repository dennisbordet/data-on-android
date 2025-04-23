package com.dbordet.michelet.data

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object HttpClient {
    private val json: Json = Json { ignoreUnknownKeys = true }
    val retrofit: Retrofit  by lazy {
        Retrofit.Builder()
            .baseUrl("https://open.tan.fr/ewp/")
            .addConverterFactory(json.asConverterFactory("application/json; charset=UTF8".toMediaType()))
            .build()
    }
}


