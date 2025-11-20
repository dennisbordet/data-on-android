package com.dbordet.michelet.data

import android.util.Log
import com.dbordet.michelet.data.local.TimeInfoDao
import com.dbordet.michelet.data.local.toDomain
import com.dbordet.michelet.data.local.toEntityForStop
import com.dbordet.michelet.domain.Stop
import com.dbordet.michelet.domain.WaitingTimeRepository
import com.dbordet.michelet.domain.TimeInfo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WaitingTimeRepositoryImpl(
    private val service: WaitingTimeService,
    private val timeInfoDao: TimeInfoDao,
) : WaitingTimeRepository {
    override suspend fun getServerWaitingTime(stop: Stop): TimeInfo {
        try {
            return service.getWaitingTime(stop.id).toModel()
        } catch (exception: Exception) {
            Log.e("WaitingTimeRepository", "Error fetching waiting time", exception)
            return TimeInfo(
                time = "5 min",
                terminus = "Michelet",
            )
        }
    }

    override fun getLatestTimeInfoForStop(stop: Stop): Flow<TimeInfo> {
        return timeInfoDao.getLatestTimeInfoForStop(stop.id).map {
            it.toDomain()
        }
    }


    /**
     * Insère un TimeInfo dans la base de données
     */
    override suspend fun saveTimeInfo(timeInfo: TimeInfo) {
        timeInfoDao.insertTimeInfo(timeInfo.toEntityForStop())
    }
}

private fun List<WaitingTimeDTO>.toModel(): TimeInfo {
    return this.first().let { firstWaitingTime ->
        TimeInfo(
            time = firstWaitingTime.temps,
            terminus = firstWaitingTime.terminus,
        )
    }
}
