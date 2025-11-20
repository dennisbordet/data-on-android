package com.dbordet.michelet.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TimeInfoDao {

    @Query("SELECT * FROM time_info WHERE stopId = :stopId ORDER BY timestamp DESC LIMIT 1")
    fun getLatestTimeInfoForStop(stopId: String): Flow<TimeInfoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTimeInfo(timeInfo: TimeInfoEntity)

}

