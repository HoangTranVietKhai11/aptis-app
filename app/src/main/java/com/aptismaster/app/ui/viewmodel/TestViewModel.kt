package com.aptismaster.app.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aptismaster.app.data.model.TestHistory
import com.aptismaster.app.data.repository.MainRepository
import kotlinx.coroutines.launch

class TestViewModel(private val repository: MainRepository) : ViewModel() {

    private val _testScore = MutableLiveData<Int>()
    val testScore: LiveData<Int> = _testScore

    fun submitTest(score: Int, total: Int, level: String) {
        viewModelScope.launch {
            val result = TestHistory(
                testName = "Mock Test",
                date = System.currentTimeMillis(),
                score = score,
                totalQuestions = total,
                timeTakenSeconds = 3600, // Placeholder
                level = level
            )
            repository.saveTestResult(result)
            _testScore.value = score
        }
    }
}
