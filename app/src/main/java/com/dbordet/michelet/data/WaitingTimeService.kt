package com.dbordet.michelet.data

import retrofit2.http.GET
import retrofit2.http.Path

interface WaitingTimeService {

    @GET("tempsattente.json/{station}")
    suspend fun getWaitingTime(@Path("station") station: String): List<WaitingTimeDTO>
}