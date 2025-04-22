package com.dbordet.michelet.domain

interface WaitingTimeRepository {
    suspend fun getWaitingTime(stop: Stop): TimeInfo
}
