package com.dbordet.michelet.domain

import kotlinx.coroutines.flow.Flow

class GetWaitingTimeMicheletUseCase(
    private val waitingTimeRepository: WaitingTimeRepository,
) {
    fun execute(): Flow<TimeInfo> {
        return waitingTimeRepository.getLatestTimeInfoForStop(micheletStop())
    }
}