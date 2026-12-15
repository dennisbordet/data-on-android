package com.dbordet.michelet.domain

import kotlinx.coroutines.flow.Flow

interface WaitingTimeRepository {
    suspend fun getServerWaitingTime(stop: Stop): FetchWaitingTimeResult

    suspend fun saveTimeInfo(timeInfo: TimeInfo)

    fun getLatestTimeInfoForStop(stop: Stop): Flow<TimeInfo>
}
