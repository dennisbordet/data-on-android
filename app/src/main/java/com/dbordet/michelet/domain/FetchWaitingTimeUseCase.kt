package com.dbordet.michelet.domain

class FetchWaitingTimeUseCase(
    private val waitingTimeRepository: WaitingTimeRepository,
) {
    suspend fun execute(): FetchWaitingTimeResult {
        val result = waitingTimeRepository.getServerWaitingTime(micheletStop())
        if (result is FetchWaitingTimeResult.Success) {
            // save in db
            waitingTimeRepository.saveTimeInfo(result.timeInfo)
        }
        return result
    }
}
