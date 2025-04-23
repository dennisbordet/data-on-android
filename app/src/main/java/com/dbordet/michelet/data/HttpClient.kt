package com.dbordet.michelet.data

import kotlinx.serialization.json.Json
import okhttp3.MediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object HttpClient {
    /**
     * Kotlinx Serialization JSON instance config
     */
    private val json: Json = Json { ignoreUnknownKeys = true }

    // TODO create by following Retrofit Doc
    val retrofit: Retrofit  by lazy {
        TODO("Create Retrofit instance with Kotlinx Serialization Converter")
    }
}


