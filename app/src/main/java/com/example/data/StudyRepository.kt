package com.example.data

import com.example.data.local.DrillStatsEntity
import com.example.data.local.GoodQuestionCheckEntity
import com.example.data.local.LectureNoteEntity
import com.example.data.local.McqCheckEntity
import com.example.data.local.PartProgressEntity
import com.example.data.local.SelfTestProgressEntity
import com.example.data.local.StudyDao
import com.example.data.local.TrapCheckEntity
import kotlinx.coroutines.flow.Flow

class StudyRepository(private val dao: StudyDao) {

    val partProgress: Flow<List<PartProgressEntity>> = dao.observePartProgress()
    val selfTestProgress: Flow<List<SelfTestProgressEntity>> = dao.observeSelfTestProgress()
    val trapChecks: Flow<List<TrapCheckEntity>> = dao.observeTrapChecks()
    val lectureNotes: Flow<List<LectureNoteEntity>> = dao.observeLectureNotes()
    val goodQuestionChecks: Flow<List<GoodQuestionCheckEntity>> = dao.observeGoodQuestionChecks()
    val mcqChecks: Flow<List<McqCheckEntity>> = dao.observeMcqChecks()
    val drillStats: Flow<DrillStatsEntity?> = dao.observeDrillStats()

    suspend fun togglePartCompleted(partId: String, current: PartProgressEntity?) {
        val updated = (current ?: PartProgressEntity(partId = partId)).copy(
            isCompleted = !(current?.isCompleted ?: false),
            updatedAt = System.currentTimeMillis()
        )
        dao.upsertPartProgress(updated)
    }

    suspend fun togglePartBookmarked(partId: String, current: PartProgressEntity?) {
        val updated = (current ?: PartProgressEntity(partId = partId)).copy(
            isBookmarked = !(current?.isBookmarked ?: false),
            updatedAt = System.currentTimeMillis()
        )
        dao.upsertPartProgress(updated)
    }

    suspend fun setSelfTestMastered(questionNumber: Int, mastered: Boolean) {
        dao.upsertSelfTestProgress(
            SelfTestProgressEntity(
                questionNumber = questionNumber,
                isMastered = mastered,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun resetSelfTest() {
        dao.clearSelfTestProgress()
    }

    suspend fun setTrapChecked(trapId: Int, checked: Boolean) {
        dao.upsertTrapCheck(TrapCheckEntity(trapId = trapId, isChecked = checked))
    }

    suspend fun saveLectureNote(topicId: String, content: String) {
        dao.upsertLectureNote(
            LectureNoteEntity(
                topicId = topicId,
                content = content,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun setGoodQuestionAsked(index: Int, asked: Boolean) {
        dao.upsertGoodQuestionCheck(GoodQuestionCheckEntity(questionIndex = index, isAsked = asked))
    }

    suspend fun setMcqRevealed(number: Int, revealed: Boolean) {
        dao.upsertMcqCheck(McqCheckEntity(mcqNumber = number, isRevealed = revealed))
    }

    suspend fun recordDrillAnswer(correct: Boolean, currentStreak: Int, existing: DrillStatsEntity?) {
        val prev = existing ?: DrillStatsEntity()
        val newStreak = if (correct) currentStreak else prev.bestStreak
        dao.upsertDrillStats(
            DrillStatsEntity(
                id = 1,
                totalAnswered = prev.totalAnswered + 1,
                totalCorrect = prev.totalCorrect + if (correct) 1 else 0,
                bestStreak = maxOf(prev.bestStreak, newStreak)
            )
        )
    }
}
