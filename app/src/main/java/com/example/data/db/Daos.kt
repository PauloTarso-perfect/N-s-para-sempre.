package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CoupleDao {
    @Query("SELECT * FROM couple_state WHERE id = 1")
    fun getCoupleState(): Flow<CoupleStateEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveCoupleState(state: CoupleStateEntity)

    @Query("UPDATE couple_state SET proposalAccepted = 1, acceptedTimestamp = :timestamp WHERE id = 1")
    suspend fun acceptProposal(timestamp: Long)

    @Query("UPDATE couple_state SET currentChapter = :chapter WHERE id = 1")
    suspend fun updateChapter(chapter: Int)
}

@Dao
interface MemoryDao {
    @Query("SELECT * FROM memories ORDER BY id ASC")
    fun getAllMemories(): Flow<List<MemoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMemory(memory: MemoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllMemories(memories: List<MemoryEntity>)
}

@Dao
interface BucketListDao {
    @Query("SELECT * FROM bucket_list ORDER BY id ASC")
    fun getAllBucketItems(): Flow<List<BucketListItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBucketItem(item: BucketListItemEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<BucketListItemEntity>)

    @Query("UPDATE bucket_list SET isCompleted = :completed, completionDate = :dateText WHERE id = :id")
    suspend fun updateCompletion(id: Long, completed: Boolean, dateText: String)
}

@Dao
interface LoveReasonDao {
    @Query("SELECT * FROM love_reasons ORDER BY number ASC")
    fun getAllReasons(): Flow<List<LoveReasonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(reasons: List<LoveReasonEntity>)
}
