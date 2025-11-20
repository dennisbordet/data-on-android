package com.dbordet.michelet.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dbordet.michelet.domain.FetchWaitingTimeUseCase
import com.dbordet.michelet.domain.GetWaitingTimeMicheletUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class MainViewModel(
    getWaitingTimeMicheletUseCase: GetWaitingTimeMicheletUseCase,
    private val fetchWaitingTimeUseCase: FetchWaitingTimeUseCase,
): ViewModel() {
    val state = getWaitingTimeMicheletUseCase.execute().map { timeInfo ->
        "${timeInfo.time} - ${timeInfo.terminus}"
    }

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            fetchWaitingTimeUseCase.execute()
        }
    }

}