package com.dbordet.michelet.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.dbordet.michelet.domain.Stop
import com.dbordet.michelet.domain.TimeInfo
import com.dbordet.michelet.domain.micheletStop

@Entity(tableName = "time_info")
data class TimeInfoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val time: String,
    val terminus: String,
    val stopId: String,
    val timestamp: Long = System.currentTimeMillis()
)

fun TimeInfoEntity.toDomain(): TimeInfo {
    return TimeInfo(
        time = time,
        terminus = terminus
    )
}

fun TimeInfo.toEntityForStop(stop: Stop = micheletStop()): TimeInfoEntity {
    return TimeInfoEntity(
        time = time,
        terminus = terminus,
        stopId = stop.id
    )
}

