package com.example.moodtracker.repository

import com.example.moodtracker.data.MoodDao
import com.example.moodtracker.data.MoodEntry
import kotlinx.coroutines.flow.Flow

class MoodRepository(private val moodDao: MoodDao) {

    val allMoods: Flow<List<MoodEntry>> = moodDao.getAllMoods()

    suspend fun addMood(mood: MoodEntry) {
        moodDao.insertMood(mood)
    }

    suspend fun deleteMood(mood: MoodEntry) {
        moodDao.deleteMood(mood)
    }
}
