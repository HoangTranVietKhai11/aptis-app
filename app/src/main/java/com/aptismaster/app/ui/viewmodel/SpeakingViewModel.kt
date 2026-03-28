package com.aptismaster.app.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.aptismaster.app.data.repository.MainRepository

class SpeakingViewModel(private val repository: MainRepository) : ViewModel() {
    private val _originalText = MutableLiveData("The quick brown fox jumps over the lazy dog.")
    val originalText: LiveData<String> = _originalText

    private val _spokenText = MutableLiveData<String>()
    val spokenText: LiveData<String> = _spokenText

    private val _score = MutableLiveData<Int>()
    val score: LiveData<Int> = _score

    fun setSpokenText(text: String) {
        _spokenText.value = text
        calculateScore(text)
    }

    private fun calculateScore(spoken: String) {
        val original = _originalText.value ?: ""
        // Very simple fuzzy matching score
        val origWords = original.lowercase().split(" ")
        val spokenWords = spoken.lowercase().split(" ")
        var matches = 0
        for (word in spokenWords) {
            if (origWords.contains(word)) matches++
        }
        val s = (matches.toFloat() / origWords.size * 100).toInt().coerceAtMost(100)
        _score.value = s
    }
}
