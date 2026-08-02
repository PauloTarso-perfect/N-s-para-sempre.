package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "proposal_state")
data class ProposalStateEntity(
    @PrimaryKey val id: Int = 1,
    val isAccepted: Boolean = false,
    val acceptedAt: Long? = null,
    val partnerName: String = "Meu Amor",
    val relationshipStartDate: String = "2024-02-14",
    val customMessage: String = "O nosso para sempre começou aqui."
)
