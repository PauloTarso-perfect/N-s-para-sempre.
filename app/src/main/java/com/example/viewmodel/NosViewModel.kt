package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.model.EasterEggProvider
import com.example.ui.components.StarNode
import com.example.ui.components.SecretMemoryNote
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class NosViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: NosRepository

    val activeChapter = MutableStateFlow(0) // 0: Intro, 1: Origem, 2: Sintonia, 3: Segredos, 4: Tempo, 5: Pedido, 6: Diário

    val memories: StateFlow<List<MemoryEntity>>
    val easterEggs: StateFlow<List<EasterEggEntity>>
    val unlockedEggsCount: StateFlow<Int>
    val proposalState: StateFlow<ProposalStateEntity?>

    // Interactive states
    val chapter1ConnectedNodes = MutableStateFlow<Set<Int>>(setOf(1))
    val chapter2Completed = MutableStateFlow(false)
    val chapter3UnlockedNotes = MutableStateFlow<Set<Int>>(setOf(1))
    val chapter4MilestoneIndex = MutableStateFlow(0)

    val partnerNameInput = MutableStateFlow("Meu Amor")
    val startDateInput = MutableStateFlow("2024-02-14")

    val starNodes = listOf(
        StarNode(1, 0.3f, 0.25f, "Primeiro Olhar", "14/02", "Aquele dia em que nossos olhares se cruzaram e tudo mudou."),
        StarNode(2, 0.7f, 0.35f, "Primeiro Risadão", "20/02", "A risada sincera que fez o mundo lá fora desacelerar."),
        StarNode(3, 0.25f, 0.6f, "A Primeira Conversa", "01/03", "Horas conversando no telefone sem ver o tempo passar."),
        StarNode(4, 0.75f, 0.7f, "O Abraço Inesquecível", "10/03", "A certeza instantânea de que aquele abraço era o meu lar.")
    )

    val secretNotes = listOf(
        SecretMemoryNote(1, "O Momento Exato", "Eu soube que me apaixonaria por você no segundo em que vi o seu sorriso sem filtro."),
        SecretMemoryNote(2, "A Promessa Secreta", "Prometo cuidar de você nos dias ensolarados e segurar sua mão nas tempestades."),
        SecretMemoryNote(3, "O Nosso Futuro", "Imagino todas as manhãs com o aroma do seu café e os nossos abraços quentinhos."),
        SecretMemoryNote(4, "O Infinito em Nós", "Não é sobre o tempo que já passou, é sobre todos os amanhãs que ainda vamos construir juntos.")
    )

    init {
        val database = AppDatabase.getDatabase(application)
        repository = NosRepository(database.memoryDao(), database.easterEggDao(), database.proposalStateDao())

        memories = repository.memories.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        easterEggs = repository.easterEggs.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        unlockedEggsCount = repository.unlockedEggsCount.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
        proposalState = repository.proposalState.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

        viewModelScope.launch {
            // Seed 100 easter eggs if database is empty
            repository.easterEggs.first().let { current ->
                if (current.isEmpty()) {
                    repository.initEasterEggs(EasterEggProvider.generateInitialEggs())
                }
            }
        }
    }

    fun connectStarNode(id: Int) {
        chapter1ConnectedNodes.update { it + id }
        unlockEasterEgg("ee_21")
    }

    fun completeChapter2() {
        chapter2Completed.value = true
        unlockEasterEgg("ee_1")
    }

    fun unlockSecretNote(id: Int) {
        chapter3UnlockedNotes.update { it + id }
        unlockEasterEgg("ee_41")
    }

    fun unlockEasterEgg(id: String) {
        viewModelScope.launch {
            repository.unlockEasterEgg(id)
        }
    }

    fun acceptProposal() {
        viewModelScope.launch {
            repository.acceptProposal(partnerNameInput.value, startDateInput.value)
            unlockEasterEgg("ee_81")
            activeChapter.value = 6 // Go directly to relationship journal!
        }
    }

    fun addMemory(title: String, desc: String, date: String, category: String) {
        viewModelScope.launch {
            repository.addMemory(
                MemoryEntity(
                    title = title,
                    description = desc,
                    date = date,
                    category = category
                )
            )
            unlockEasterEgg("ee_82")
        }
    }

    fun deleteMemory(id: Long) {
        viewModelScope.launch {
            repository.deleteMemory(id)
        }
    }
}
