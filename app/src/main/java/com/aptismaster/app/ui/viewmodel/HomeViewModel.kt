package com.aptismaster.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.aptismaster.app.data.model.UserProgress
import com.aptismaster.app.data.repository.MainRepository
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: MainRepository) : ViewModel() {

    val userProgress = repository.getUserProgress().asLiveData()
    val testHistory = repository.getTestHistory().asLiveData()

    init {
        viewModelScope.launch {
            repository.initializeVocabularyIfNeeded()
            // Initialize other things if needed
        }
    }

    fun updateProgress(xp: Int) {
        viewModelScope.launch {
            val currentProgress = userProgress.value ?: UserProgress()
            currentProgress.totalXp += xp
            // Level up logic (simple)
            currentProgress.level = (currentProgress.totalXp / 100) + 1
            repository.saveUserProgress(currentProgress)
        }
    }
}
