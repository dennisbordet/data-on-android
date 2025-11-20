package com.dbordet.michelet.domain

class FetchWaitingTimeUseCase(
    private val waitingTimeRepository: WaitingTimeRepository,
) {
    suspend fun execute() {
        return waitingTimeRepository.getServerWaitingTime(micheletStop()).let { 
            // save in db
            waitingTimeRepository.saveTimeInfo(it)
        }
    }
}