package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MemoryDao {
    @Query("SELECT * FROM memories ORDER BY timestamp DESC")
    fun getAllMemories(): Flow<List<MemoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMemory(memory: MemoryEntity)

    @Query("DELETE FROM memories WHERE id = :id")
    suspend fun deleteMemory(id: Long)
}

@Dao
interface EasterEggDao {
    @Query("SELECT * FROM easter_eggs ORDER BY id ASC")
    fun getAllEasterEggs(): Flow<List<EasterEggEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(eggs: List<EasterEggEntity>)

    @Query("UPDATE easter_eggs SET unlocked = 1, unlockedAt = :timestamp WHERE id = :id")
    suspend fun unlockEasterEgg(id: String, timestamp: Long = System.currentTimeMillis())

    @Query("SELECT COUNT(*) FROM easter_eggs WHERE unlocked = 1")
    fun getUnlockedCount(): Flow<Int>
}

@Dao
interface ProposalStateDao {
    @Query("SELECT * FROM proposal_state WHERE id = 1")
    fun getProposalState(): Flow<ProposalStateEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProposalState(state: ProposalStateEntity)
}
