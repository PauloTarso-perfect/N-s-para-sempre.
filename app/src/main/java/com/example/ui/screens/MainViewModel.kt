package com.example.ui.screens

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.*
import com.example.data.model.AstronomyCapsule
import com.example.data.model.InitialContentData
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val db = NosDatabase.getInstance(application)
    private val coupleDao = db.coupleDao()
    private val memoryDao = db.memoryDao()
    private val bucketListDao = db.bucketListDao()
    private val loveReasonDao = db.loveReasonDao()

    val coupleState: StateFlow<CoupleStateEntity?> = coupleDao.getCoupleState()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    val memories: StateFlow<List<MemoryEntity>> = memoryDao.getAllMemories()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val bucketList: StateFlow<List<BucketListItemEntity>> = bucketListDao.getAllBucketItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val loveReasons: StateFlow<List<LoveReasonEntity>> = loveReasonDao.getAllReasons()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val astronomyCapsule = AstronomyCapsule()

    // Days since story started (24/06/2026)
    val daysTogether: StateFlow<Long> = flow {
        while (true) {
            val startCal = Calendar.getInstance().apply {
                set(2026, Calendar.JUNE, 24, 0, 0, 0)
                set(Calendar.MILLISECOND, 0)
            }
            val nowMs = System.currentTimeMillis()
            val diffMs = nowMs - startCal.timeInMillis
            val days = if (diffMs < 0) 0L else (diffMs / (1000 * 60 * 60 * 24))
            emit(days)
            kotlinx.coroutines.delay(60000) // update every minute
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    // Days as official couple
    fun getDaysAsCouple(acceptedTimestamp: Long): Long {
        if (acceptedTimestamp <= 0) return 0
        val diffMs = System.currentTimeMillis() - acceptedTimestamp
        return if (diffMs < 0) 0L else (diffMs / (1000 * 60 * 60 * 24))
    }

    init {
        viewModelScope.launch {
            try {
                // Seed initial state if empty
                val current = db.coupleDao().getCoupleState().firstOrNull()
                if (current == null) {
                    db.coupleDao().saveCoupleState(CoupleStateEntity())
                }
                if (db.memoryDao().getAllMemories().firstOrNull().isNullOrEmpty()) {
                    db.memoryDao().insertAllMemories(InitialContentData.initialMemories)
                }
                if (db.bucketListDao().getAllBucketItems().firstOrNull().isNullOrEmpty()) {
                    db.bucketListDao().insertAll(InitialContentData.initialBucketList)
                }
                if (db.loveReasonDao().getAllReasons().firstOrNull().isNullOrEmpty()) {
                    db.loveReasonDao().insertAll(InitialContentData.initialLoveReasons)
                }
            } catch (e: Throwable) {
                e.printStackTrace()
            }
        }
    }

    fun setChapter(chapter: Int) {
        viewModelScope.launch {
            coupleDao.updateChapter(chapter)
        }
    }

    fun acceptProposal() {
        viewModelScope.launch {
            coupleDao.acceptProposal(System.currentTimeMillis())
        }
    }

    fun addMemory(title: String, description: String, dateText: String) {
        viewModelScope.launch {
            memoryDao.insertMemory(
                MemoryEntity(
                    title = title,
                    description = description,
                    dateText = dateText,
                    iconName = "favorite",
                    isHighlight = true
                )
            )
        }
    }

    fun addBucketItem(title: String, category: String) {
        viewModelScope.launch {
            bucketListDao.insertBucketItem(
                BucketListItemEntity(
                    title = title,
                    category = category,
                    isCompleted = false
                )
            )
        }
    }

    fun toggleBucketCompletion(id: Long, currentCompleted: Boolean) {
        viewModelScope.launch {
            val date = if (!currentCompleted) {
                java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
            } else ""
            bucketListDao.updateCompletion(id, !currentCompleted, date)
        }
    }
}
