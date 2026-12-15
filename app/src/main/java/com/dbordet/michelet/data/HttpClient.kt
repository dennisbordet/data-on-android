package com.dbordet.michelet.data

import com.dbordet.michelet.data.siri.SiriConfig
import com.dbordet.michelet.data.siri.siriXml
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object HttpClient {
    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(SiriConfig.BASE_URL)
            // Même converter qu'avant (kotlinx.serialization), mais avec un format XML au lieu de JSON
            .addConverterFactory(siriXml.asConverterFactory("application/xml; charset=UTF-8".toMediaType()))
            .build()
    }
}
