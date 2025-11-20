package com.dbordet.michelet.domain

import com.dbordet.michelet.data.local.toEntityForStop
import kotlinx.coroutines.flow.Flow

interface WaitingTimeRepository {
    suspend fun getServerWaitingTime(stop: Stop): TimeInfo

    suspend fun saveTimeInfo(timeInfo: TimeInfo)

    fun getLatestTimeInfoForStop(stop: Stop): Flow<TimeInfo>
}
