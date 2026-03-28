package com.aptismaster.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aptismaster.app.data.repository.MainRepository

class ViewModelFactory(private val repository: MainRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> HomeViewModel(repository) as T
            modelClass.isAssignableFrom(VocabularyViewModel::class.java) -> VocabularyViewModel(repository) as T
            modelClass.isAssignableFrom(GrammarViewModel::class.java) -> GrammarViewModel(repository) as T
            modelClass.isAssignableFrom(ListeningViewModel::class.java) -> ListeningViewModel(repository) as T
            modelClass.isAssignableFrom(SpeakingViewModel::class.java) -> SpeakingViewModel(repository) as T
            modelClass.isAssignableFrom(ChatbotViewModel::class.java) -> ChatbotViewModel(repository) as T
            modelClass.isAssignableFrom(TestViewModel::class.java) -> TestViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
