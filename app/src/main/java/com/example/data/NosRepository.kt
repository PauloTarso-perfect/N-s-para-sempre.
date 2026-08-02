package com.example.data

import kotlinx.coroutines.flow.Flow

class NosRepository(
    private val memoryDao: MemoryDao,
    private val easterEggDao: EasterEggDao,
    private val proposalStateDao: ProposalStateDao
) {
    val memories: Flow<List<MemoryEntity>> = memoryDao.getAllMemories()
    val easterEggs: Flow<List<EasterEggEntity>> = easterEggDao.getAllEasterEggs()
    val unlockedEggsCount: Flow<Int> = easterEggDao.getUnlockedCount()
    val proposalState: Flow<ProposalStateEntity?> = proposalStateDao.getProposalState()

    suspend fun addMemory(memory: MemoryEntity) {
        memoryDao.insertMemory(memory)
    }

    suspend fun deleteMemory(id: Long) {
        memoryDao.deleteMemory(id)
    }

    suspend fun initEasterEggs(eggs: List<EasterEggEntity>) {
        easterEggDao.insertAll(eggs)
    }

    suspend fun unlockEasterEgg(id: String) {
        easterEggDao.unlockEasterEgg(id)
    }

    suspend fun acceptProposal(partnerName: String, startDate: String) {
        proposalStateDao.saveProposalState(
            ProposalStateEntity(
                id = 1,
                isAccepted = true,
                acceptedAt = System.currentTimeMillis(),
                partnerName = partnerName,
                relationshipStartDate = startDate
            )
        )
    }
}
