package com.aptismaster.app.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.aptismaster.app.data.model.ListeningPassage
import com.aptismaster.app.data.repository.MainRepository

class ListeningViewModel(private val repository: MainRepository) : ViewModel() {

    private val _passages = MutableLiveData<List<ListeningPassage>>()
    val passages: LiveData<List<ListeningPassage>> = _passages

    init {
        _passages.value = repository.getListeningPassages()
    }
}
