package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        CoupleStateEntity::class,
        MemoryEntity::class,
        BucketListItemEntity::class,
        LoveReasonEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class NosDatabase : RoomDatabase() {
    abstract fun coupleDao(): CoupleDao
    abstract fun memoryDao(): MemoryDao
    abstract fun bucketListDao(): BucketListDao
    abstract fun loveReasonDao(): LoveReasonDao

    companion object {
        @Volatile
        private var INSTANCE: NosDatabase? = null

        fun getInstance(context: Context): NosDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NosDatabase::class.java,
                    "nos_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
