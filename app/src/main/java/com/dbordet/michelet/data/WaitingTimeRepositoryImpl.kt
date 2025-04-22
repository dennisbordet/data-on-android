package com.dbordet.michelet.data

import com.dbordet.michelet.domain.Stop
import com.dbordet.michelet.domain.WaitingTimeRepository
import com.dbordet.michelet.domain.TimeInfo

class WaitingTimeRepositoryImpl: WaitingTimeRepository {
    override suspend fun getWaitingTime(stop : Stop): TimeInfo {
       return TimeInfo(
            time = "5 min",
            terminus = "Michelet",
       )
    }
}