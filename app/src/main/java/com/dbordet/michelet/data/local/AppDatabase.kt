package com.dbordet.michelet.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [TimeInfoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun timeInfoDao(): TimeInfoDao

    companion object {
        const val DATABASE_NAME = "michelet_db"
    }
}

