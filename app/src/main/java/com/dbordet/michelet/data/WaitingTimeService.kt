package com.dbordet.michelet.data

import com.dbordet.michelet.data.siri.SiriRequestDTO
import com.dbordet.michelet.data.siri.SiriResponseDTO
import retrofit2.http.Body
import retrofit2.http.POST

interface WaitingTimeService {

    /**
     * Ancienne API Tan : GET tempsattente.json/{station} → JSON.
     * Nouvelle API Naolib (SIRI) : POST services, corps XML → réponse XML.
     */
    @POST("services")
    suspend fun getStopMonitoring(@Body request: SiriRequestDTO): SiriResponseDTO
}
