package com.aptismaster.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vocabulary")
data class Vocabulary(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val word: String,
    val meaning: String,
    val phonetic: String? = null,
    val example: String,
    val level: String, // beginner, intermediate, advanced
    val category: String,
    val isFavorite: Boolean = false,
    val lastReviewed: Long = 0,
    val masteryLevel: Int = 0 // 0-5 for spaced repetition
)

data class GrammarTopic(
    val id: String,
    val title: String,
    val level: String,
    val explanation: String,
    val examples: List<String>,
    val questions: List<QuizQuestion>
)

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class ListeningPassage(
    val id: String,
    val title: String,
    val level: String,
    val audioFileName: String,
    val transcript: String,
    val questions: List<QuizQuestion>
)

data class ChatbotFlow(
    val id: String,
    val topic: String,
    val initialMessage: String,
    val messageNodes: List<MessageNode>
)

data class MessageNode(
    val nodeId: String,
    val message: String,
    val userOptions: List<UserOption>
)

data class UserOption(
    val text: String,
    val nextNodeId: String?,
    val xpReward: Int = 5
)

@Entity(tableName = "test_history")
data class TestHistory(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val testName: String,
    val date: Long,
    val score: Int,
    val totalQuestions: Int,
    val timeTakenSeconds: Int,
    val level: String
)

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey val id: String = "current_user",
    var totalXp: Int = 0,
    var level: Int = 1,
    var currentStreak: Int = 0,
    var lastActiveDate: Long = 0,
    var vocabularyLearnedCount: Int = 0,
    var testsCompletedCount: Int = 0,
    var dailyGoalXp: Int = 50
)
