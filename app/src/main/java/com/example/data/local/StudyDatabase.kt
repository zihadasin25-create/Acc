package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        PartProgressEntity::class,
        SelfTestProgressEntity::class,
        TrapCheckEntity::class,
        LectureNoteEntity::class,
        GoodQuestionCheckEntity::class,
        McqCheckEntity::class,
        DrillStatsEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class StudyDatabase : RoomDatabase() {
    abstract fun studyDao(): StudyDao

    companion object {
        @Volatile
        private var instance: StudyDatabase? = null

        fun getInstance(context: Context): StudyDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    StudyDatabase::class.java,
                    "ledger_ch4_study.db"
                ).build().also { instance = it }
            }
    }
}
