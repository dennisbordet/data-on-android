package com.dbordet.michelet

import com.dbordet.michelet.data.WaitingTimeRepositoryImpl
import com.dbordet.michelet.domain.GetWaitingTimeMicheletUseCase
import com.dbordet.michelet.domain.WaitingTimeRepository
import com.dbordet.michelet.ui.MainViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule =
    module {
        viewModelOf(::MainViewModel)
        factoryOf<WaitingTimeRepository>(::WaitingTimeRepositoryImpl)
        factoryOf(::GetWaitingTimeMicheletUseCase)
    }
