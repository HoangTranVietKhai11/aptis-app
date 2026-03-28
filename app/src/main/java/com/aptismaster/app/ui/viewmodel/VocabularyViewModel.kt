package com.aptismaster.app.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.aptismaster.app.data.model.Vocabulary
import com.aptismaster.app.data.repository.MainRepository
import kotlinx.coroutines.launch

class VocabularyViewModel(private val repository: MainRepository) : ViewModel() {

    private val _currentLevel = MutableLiveData("beginner")
    val currentLevel: LiveData<String> = _currentLevel

    // Switch vocabulary based on level
    val vocabularyList = repository.getVocabularyByLevel("beginner").asLiveData() 

    fun setLevel(level: String) {
        _currentLevel.value = level
        // In a real app, you'd trigger a new flow from repository here
    }

    fun markAsKnewIt(vocabulary: Vocabulary) {
        viewModelScope.launch {
            val updated = vocabulary.copy(
                masteryLevel = (vocabulary.masteryLevel + 1).coerceAtMost(5),
                lastReviewed = System.currentTimeMillis()
            )
            repository.updateVocabulary(updated)
        }
    }
}
