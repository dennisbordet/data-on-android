package com.dbordet.michelet

import androidx.room.Room
import com.dbordet.michelet.data.HttpClient
import com.dbordet.michelet.data.WaitingTimeRepositoryImpl
import com.dbordet.michelet.data.WaitingTimeService
import com.dbordet.michelet.data.local.AppDatabase
import com.dbordet.michelet.domain.FetchWaitingTimeUseCase
import com.dbordet.michelet.domain.GetWaitingTimeMicheletUseCase
import com.dbordet.michelet.domain.WaitingTimeRepository
import com.dbordet.michelet.ui.MainViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import retrofit2.create

val appModule =
    module {
        viewModelOf(::MainViewModel)
        factory<WaitingTimeService> { HttpClient.retrofit.create<WaitingTimeService>() }
        factory<WaitingTimeRepository> {WaitingTimeRepositoryImpl(get(),get()) }
        factoryOf(::GetWaitingTimeMicheletUseCase)
        factoryOf(::FetchWaitingTimeUseCase)

        single { constructDB(context = get()) }
        factory { get<AppDatabase>().timeInfoDao() }
    }

private fun constructDB(context: android.content.Context): AppDatabase {
    return Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        AppDatabase.DATABASE_NAME
    ).fallbackToDestructiveMigration()
        .build()
}
