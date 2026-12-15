package com.dbordet.michelet.data

import android.util.Log
import com.dbordet.michelet.data.local.TimeInfoDao
import com.dbordet.michelet.data.local.toDomain
import com.dbordet.michelet.data.local.toEntityForStop
import com.dbordet.michelet.data.siri.stopMonitoringRequest
import com.dbordet.michelet.data.siri.toNextTimeInfo
import com.dbordet.michelet.domain.FetchWaitingTimeResult
import com.dbordet.michelet.domain.Stop
import com.dbordet.michelet.domain.TimeInfo
import com.dbordet.michelet.domain.WaitingTimeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import java.time.Instant
import kotlin.coroutines.cancellation.CancellationException

class WaitingTimeRepositoryImpl(
    private val service: WaitingTimeService,
    private val timeInfoDao: TimeInfoDao,
) : WaitingTimeRepository {
    override suspend fun getServerWaitingTime(stop: Stop): FetchWaitingTimeResult {
        val now = Instant.now()
        return try {
            val response = service.getStopMonitoring(stopMonitoringRequest(stop.id, now))

            if (response.serviceDelivery.stopMonitoringDeliveries.any { !it.status }) {
                return FetchWaitingTimeResult.ServerError(code = null)
            }

            when (val timeInfo = response.toNextTimeInfo(now)) {
                null -> FetchWaitingTimeResult.NoDeparture
                else -> FetchWaitingTimeResult.Success(timeInfo)
            }
        } catch (exception: CancellationException) {
            throw exception // ne jamais avaler l'annulation d'une coroutine
        } catch (exception: HttpException) {
            Log.e(TAG, "HTTP error ${exception.code()}", exception)
            if (exception.code() == 429) {
                FetchWaitingTimeResult.TooManyRequests
            } else {
                FetchWaitingTimeResult.ServerError(exception.code())
            }
        } catch (exception: IOException) {
            Log.e(TAG, "Network error", exception)
            FetchWaitingTimeResult.NetworkError
        } catch (exception: Exception) {
            // XML invalide (xmlutil / kotlinx.serialization) ou date illisible (DateTimeParseException)
            Log.e(TAG, "Invalid response", exception)
            FetchWaitingTimeResult.InvalidResponse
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

    private companion object {
        const val TAG = "WaitingTimeRepository"
    }
}
