package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "couple_state")
data class CoupleStateEntity(
    @PrimaryKey val id: Int = 1,
    val proposalAccepted: Boolean = false,
    val acceptedTimestamp: Long = 0L,
    val startDate: String = "2026-06-24",
    val coupleName: String = "Duda & Paulo",
    val customNote: String = "O começo de um amor inesquecível.",
    val currentChapter: Int = 1
)

@Entity(tableName = "memories")
data class MemoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val dateText: String,
    val description: String,
    val iconName: String = "favorite",
    val imageResName: String = "",
    val isHighlight: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "bucket_list")
data class BucketListItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String = "Viagem",
    val isCompleted: Boolean = false,
    val completionDate: String = ""
)

@Entity(tableName = "love_reasons")
data class LoveReasonEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val number: Int,
    val reason: String
)
