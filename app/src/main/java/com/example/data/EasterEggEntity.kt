package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "easter_eggs")
data class EasterEggEntity(
    @PrimaryKey val id: String, // e.g. "ee_001"
    val title: String,
    val description: String,
    val category: String, // Engraçado, Romântico, Escondido, Sazonal, Horário, Desbloqueável
    val hint: String,
    val unlocked: Boolean = false,
    val unlockedAt: Long? = null
)
