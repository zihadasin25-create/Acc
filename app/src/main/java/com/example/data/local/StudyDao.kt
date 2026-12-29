package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyDao {
    @Query("SELECT * FROM part_progress")
    fun observePartProgress(): Flow<List<PartProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPartProgress(item: PartProgressEntity)

    @Query("SELECT * FROM self_test_progress")
    fun observeSelfTestProgress(): Flow<List<SelfTestProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSelfTestProgress(item: SelfTestProgressEntity)

    @Query("DELETE FROM self_test_progress")
    suspend fun clearSelfTestProgress()

    @Query("SELECT * FROM trap_checks")
    fun observeTrapChecks(): Flow<List<TrapCheckEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTrapCheck(item: TrapCheckEntity)

    @Query("SELECT * FROM lecture_notes")
    fun observeLectureNotes(): Flow<List<LectureNoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLectureNote(note: LectureNoteEntity)

    @Query("SELECT * FROM good_question_checks")
    fun observeGoodQuestionChecks(): Flow<List<GoodQuestionCheckEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertGoodQuestionCheck(item: GoodQuestionCheckEntity)

    @Query("SELECT * FROM mcq_checks")
    fun observeMcqChecks(): Flow<List<McqCheckEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMcqCheck(item: McqCheckEntity)

    @Query("SELECT * FROM drill_stats WHERE id = 1")
    fun observeDrillStats(): Flow<DrillStatsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDrillStats(stats: DrillStatsEntity)
}
