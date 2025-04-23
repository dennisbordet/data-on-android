package com.dbordet.michelet.data

import android.util.Log
import com.dbordet.michelet.domain.Stop
import com.dbordet.michelet.domain.WaitingTimeRepository
import com.dbordet.michelet.domain.TimeInfo

class WaitingTimeRepositoryImpl(
    private val service: WaitingTimeService,
) : WaitingTimeRepository {
    override suspend fun getWaitingTime(stop: Stop): TimeInfo {
        // TODO next use service to get data from server
        return TimeInfo(
            time = "5 min",
            terminus = "Michelet",
        )
    }
}

private fun  List<WaitingTimeDTO>.toModel(): TimeInfo {
    return this.first().let { firstWaitingTime ->
        TimeInfo(
            time = firstWaitingTime.oneFieldIWantToGetFromServer,
            terminus = firstWaitingTime.anotherFieldIWantToGetFromServer,
        )
    }
}
