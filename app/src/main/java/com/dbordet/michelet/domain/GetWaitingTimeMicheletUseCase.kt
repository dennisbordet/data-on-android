package com.dbordet.michelet.domain

class GetWaitingTimeMicheletUseCase(
    private val waitingTimeRepository: WaitingTimeRepository,
) {
    suspend fun execute(): TimeInfo {
        return waitingTimeRepository.getWaitingTime(micheletStop())
    }
}