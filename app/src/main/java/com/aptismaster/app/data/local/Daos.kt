package com.aptismaster.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.aptismaster.app.data.model.TestHistory
import com.aptismaster.app.data.model.UserProgress
import com.aptismaster.app.data.model.Vocabulary
import kotlinx.coroutines.flow.Flow

@Dao
interface VocabularyDao {
    @Query("SELECT * FROM vocabulary WHERE level = :level")
    fun getVocabularyByLevel(level: String): Flow<List<Vocabulary>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocabulary(vocabList: List<Vocabulary>)

    @Update
    suspend fun updateVocabulary(vocabulary: Vocabulary)
}

@Dao
interface TestHistoryDao {
    @Query("SELECT * FROM test_history ORDER BY date DESC")
    fun getTestHistory(): Flow<List<TestHistory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTestHistory(testHistory: TestHistory)
}

@Dao
interface UserProgressDao {
    @Query("SELECT * FROM user_progress WHERE id = 'current_user' LIMIT 1")
    fun getUserProgress(): Flow<UserProgress?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: UserProgress)
}
