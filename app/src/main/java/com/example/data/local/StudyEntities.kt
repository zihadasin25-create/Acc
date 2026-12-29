package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "part_progress")
data class PartProgressEntity(
    @PrimaryKey val partId: String,
    val isCompleted: Boolean = false,
    val isBookmarked: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "self_test_progress")
data class SelfTestProgressEntity(
    @PrimaryKey val questionNumber: Int,
    val isMastered: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "trap_checks")
data class TrapCheckEntity(
    @PrimaryKey val trapId: Int,
    val isChecked: Boolean = false
)

@Entity(tableName = "lecture_notes")
data class LectureNoteEntity(
    @PrimaryKey val topicId: String,
    val content: String = "",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "good_question_checks")
data class GoodQuestionCheckEntity(
    @PrimaryKey val questionIndex: Int,
    val isAsked: Boolean = false
)

@Entity(tableName = "mcq_checks")
data class McqCheckEntity(
    @PrimaryKey val mcqNumber: Int,
    val isRevealed: Boolean = false
)

@Entity(tableName = "drill_stats")
data class DrillStatsEntity(
    @PrimaryKey val id: Int = 1,
    val totalAnswered: Int = 0,
    val totalCorrect: Int = 0,
    val bestStreak: Int = 0
)
