package com.aptismaster.app.data.repository

import android.content.Context
import com.aptismaster.app.data.local.AppDatabase
import com.aptismaster.app.data.model.GrammarTopic
import com.aptismaster.app.data.model.ListeningPassage
import com.aptismaster.app.data.model.Vocabulary
import com.aptismaster.app.utils.JsonUtils
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class MainRepository(private val context: Context, private val database: AppDatabase) {

    private val vocabularyDao = database.vocabularyDao()
    private val userProgressDao = database.userProgressDao()
    private val testHistoryDao = database.testHistoryDao()

    // Vocabulary
    suspend fun initializeVocabularyIfNeeded() {
        val count = vocabularyDao.getVocabularyByLevel("beginner").first().size
        if (count == 0) {
            val typeToken = object : TypeToken<List<Vocabulary>>() {}
            val vocabFromAssets = JsonUtils.loadListFromAsset(context, "vocabulary.json", typeToken)
            vocabularyDao.insertVocabulary(vocabFromAssets)
        }
    }

    fun getVocabularyByLevel(level: String): Flow<List<Vocabulary>> = vocabularyDao.getVocabularyByLevel(level)

    suspend fun updateVocabulary(vocabulary: Vocabulary) = vocabularyDao.updateVocabulary(vocabulary)

    // Grammar
    fun getGrammarTopics(): List<GrammarTopic> {
        val typeToken = object : TypeToken<List<GrammarTopic>>() {}
        return JsonUtils.loadListFromAsset(context, "grammar.json", typeToken)
    }

    // Listening
    fun getListeningPassages(): List<ListeningPassage> {
        val typeToken = object : TypeToken<List<ListeningPassage>>() {}
        return JsonUtils.loadListFromAsset(context, "listening.json", typeToken)
    }

    // User Progress
    fun getUserProgress() = userProgressDao.getUserProgress()

    suspend fun saveUserProgress(progress: com.aptismaster.app.data.model.UserProgress) {
        userProgressDao.insertProgress(progress)
    }

    // Test History
    fun getTestHistory() = testHistoryDao.getTestHistory()

    suspend fun saveTestResult(testHistory: com.aptismaster.app.data.model.TestHistory) {
        testHistoryDao.insertTestHistory(testHistory)
    }
}
