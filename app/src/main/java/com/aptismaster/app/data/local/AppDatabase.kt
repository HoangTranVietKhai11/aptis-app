package com.aptismaster.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.aptismaster.app.data.model.TestHistory
import com.aptismaster.app.data.model.UserProgress
import com.aptismaster.app.data.model.Vocabulary

@Database(entities = [Vocabulary::class, TestHistory::class, UserProgress::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun vocabularyDao(): VocabularyDao
    abstract fun testHistoryDao(): TestHistoryDao
    abstract fun userProgressDao(): UserProgressDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "aptis_master_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
