package com.dbordet.michelet.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dbordet.michelet.domain.GetWaitingTimeMicheletUseCase
import com.dbordet.michelet.domain.WaitingTimeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch

class MainViewModel(
    private val getWaitingTimeMicheletUseCase: GetWaitingTimeMicheletUseCase,
): ViewModel() {
    val state = MutableStateFlow<String>("no data")

    init {
        viewModelScope.launch {
            val timeInfo = getWaitingTimeMicheletUseCase.execute()
            state.value = "${timeInfo.time} - ${timeInfo.terminus}"
        }
    }

}