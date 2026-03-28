package com.aptismaster.app.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.aptismaster.app.data.model.GrammarTopic
import com.aptismaster.app.data.repository.MainRepository

class GrammarViewModel(private val repository: MainRepository) : ViewModel() {

    private val _grammarTopics = MutableLiveData<List<GrammarTopic>>()
    val grammarTopics: LiveData<List<GrammarTopic>> = _grammarTopics

    init {
        loadTopics()
    }

    private fun loadTopics() {
        _grammarTopics.value = repository.getGrammarTopics()
    }
}
