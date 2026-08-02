package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "memories")
data class MemoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String,
    val date: String,
    val category: String = "Memória",
    val favorite: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)
