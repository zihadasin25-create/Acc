package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.Chapter4Content
import com.example.data.DrillCategory
import com.example.data.PracticeContent
import com.example.data.ShortcutTarget
import com.example.data.SittingGroup
import com.example.data.StudyRepository
import com.example.data.local.DrillStatsEntity
import com.example.data.local.LectureNoteEntity
import com.example.data.local.PartProgressEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class MainTab(val label: String) {
    STUDY("Study"),
    WORKSHEET("Worksheet"),
    PRACTICE("Practice"),
    NOTES("Notes")
}

enum class WorksheetSubTab(val label: String) {
    WORKSHEET("10-Col"),
    STATEMENTS("Statements"),
    CLOSING("Closing"),
    POST_CLOSING("Post-Close"),
    CLASSIFIED("Classified")
}

enum class PracticeSubTab(val label: String) {
    SELF_TEST("Self-Test"),
    DRILLS("Drills"),
    TRAPS("Traps"),
    BOOK_KEY("Book Key")
}

enum class NotesSubTab(val label: String) {
    CHEAT_SHEET("Cheat Sheet"),
    LECTURE_SHEET("Class Notes"),
    GLOSSARY("Glossary")
}

enum class SelfTestFilter(val label: String) {
    ALL("All (13)"),
    UNMASTERED("To Learn"),
    MASTERED("Mastered")
}

data class StudyNavState(
    val currentTab: MainTab = MainTab.STUDY,
    val worksheetSubTab: WorksheetSubTab = WorksheetSubTab.WORKSHEET,
    val practiceSubTab: PracticeSubTab = PracticeSubTab.SELF_TEST,
    val notesSubTab: NotesSubTab = NotesSubTab.CHEAT_SHEET,
    val openPartId: String? = null,
    val selectedSitting: SittingGroup? = null,
    val studySearch: String = "",
    val selectedAdjustmentCode: String? = null,
    val compactWorksheet: Boolean = false,
    val selfTestFilter: SelfTestFilter = SelfTestFilter.ALL,
    val revealedSelfTestNumbers: Set<Int> = emptySet(),
    val selectedDrillCategory: DrillCategory? = null,
    val drillIndex: Int = 0,
    val drillSelectedOption: Int? = null,
    val drillCurrentStreak: Int = 0,
    val glossaryQuery: String = "",
    val expandedGlossaryTerms: Set<String> = emptySet()
)

data class StudyUiState(
    val nav: StudyNavState = StudyNavState(),
    val partProgress: Map<String, PartProgressEntity> = emptyMap(),
    val masteredSelfTests: Set<Int> = emptySet(),
    val checkedTraps: Set<Int> = emptySet(),
    val lectureNotes: Map<String, LectureNoteEntity> = emptyMap(),
    val askedQuestions: Set<Int> = emptySet(),
    val revealedMcqs: Set<Int> = emptySet(),
    val drillStats: DrillStatsEntity = DrillStatsEntity()
) {
    val completedPartsCount: Int
        get() = Chapter4Content.parts.count { partProgress[it.id]?.isCompleted == true }

    val totalPartsCount: Int
        get() = Chapter4Content.parts.size

    val overallMasteryFraction: Float
        get() {
            val partsDone = completedPartsCount.toFloat()
            val testsDone = masteredSelfTests.size.toFloat()
            val trapsDone = checkedTraps.size.toFloat()
            val total = (totalPartsCount + PracticeContent.selfTestQuestions.size + PracticeContent.trapsToWatch.size).toFloat()
            return if (total > 0f) (partsDone + testsDone + trapsDone) / total else 0f
        }
}

private data class LocalPersistenceSnapshot(
    val parts: Map<String, PartProgressEntity>,
    val selfTests: Set<Int>,
    val traps: Set<Int>,
    val notes: Map<String, LectureNoteEntity>,
    val askedQuestions: Set<Int>,
    val revealedMcqs: Set<Int>,
    val drillStats: DrillStatsEntity
)

class StudyViewModel(private val repository: StudyRepository) : ViewModel() {

    private val navState = MutableStateFlow(StudyNavState())

    private val persistenceFlow = combine(
        repository.partProgress,
        repository.selfTestProgress,
        repository.trapChecks,
        repository.lectureNotes,
        repository.goodQuestionChecks
    ) { parts, selfTests, traps, notes, questions ->
        Quint(
            parts.associateBy { it.partId },
            selfTests.filter { it.isMastered }.map { it.questionNumber }.toSet(),
            traps.filter { it.isChecked }.map { it.trapId }.toSet(),
            notes.associateBy { it.topicId },
            questions.filter { it.isAsked }.map { it.questionIndex }.toSet()
        )
    }.combine(
        combine(repository.mcqChecks, repository.drillStats) { mcqs, stats ->
            mcqs.filter { it.isRevealed }.map { it.mcqNumber }.toSet() to (stats ?: DrillStatsEntity())
        }
    ) { base, (mcqs, stats) ->
        LocalPersistenceSnapshot(
            parts = base.a,
            selfTests = base.b,
            traps = base.c,
            notes = base.d,
            askedQuestions = base.e,
            revealedMcqs = mcqs,
            drillStats = stats
        )
    }

    val uiState: StateFlow<StudyUiState> = combine(navState, persistenceFlow) { nav, snap ->
        StudyUiState(
            nav = nav,
            partProgress = snap.parts,
            masteredSelfTests = snap.selfTests,
            checkedTraps = snap.traps,
            lectureNotes = snap.notes,
            askedQuestions = snap.askedQuestions,
            revealedMcqs = snap.revealedMcqs,
            drillStats = snap.drillStats
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = StudyUiState()
    )

    fun selectTab(tab: MainTab) {
        navState.update { it.copy(currentTab = tab, openPartId = null) }
    }

    fun selectWorksheetSubTab(subTab: WorksheetSubTab) {
        navState.update { it.copy(worksheetSubTab = subTab) }
    }

    fun selectPracticeSubTab(subTab: PracticeSubTab) {
        navState.update { it.copy(practiceSubTab = subTab) }
    }

    fun selectNotesSubTab(subTab: NotesSubTab) {
        navState.update { it.copy(notesSubTab = subTab) }
    }

    fun openPart(partId: String) {
        navState.update { it.copy(openPartId = partId) }
    }

    fun closePart() {
        navState.update { it.copy(openPartId = null) }
    }

    fun navigateShortcut(target: ShortcutTarget) {
        navState.update {
            when (target) {
                ShortcutTarget.WORKSHEET -> it.copy(currentTab = MainTab.WORKSHEET, worksheetSubTab = WorksheetSubTab.WORKSHEET, openPartId = null)
                ShortcutTarget.STATEMENTS -> it.copy(currentTab = MainTab.WORKSHEET, worksheetSubTab = WorksheetSubTab.STATEMENTS, openPartId = null)
                ShortcutTarget.CLOSING -> it.copy(currentTab = MainTab.WORKSHEET, worksheetSubTab = WorksheetSubTab.CLOSING, openPartId = null)
                ShortcutTarget.POST_CLOSING -> it.copy(currentTab = MainTab.WORKSHEET, worksheetSubTab = WorksheetSubTab.POST_CLOSING, openPartId = null)
                ShortcutTarget.CLASSIFIED -> it.copy(currentTab = MainTab.WORKSHEET, worksheetSubTab = WorksheetSubTab.CLASSIFIED, openPartId = null)
                ShortcutTarget.SELF_TEST -> it.copy(currentTab = MainTab.PRACTICE, practiceSubTab = PracticeSubTab.SELF_TEST, openPartId = null)
                ShortcutTarget.TRAPS -> it.copy(currentTab = MainTab.PRACTICE, practiceSubTab = PracticeSubTab.TRAPS, openPartId = null)
                ShortcutTarget.BOOK_KEY -> it.copy(currentTab = MainTab.PRACTICE, practiceSubTab = PracticeSubTab.BOOK_KEY, openPartId = null)
                ShortcutTarget.LECTURE_SHEET -> it.copy(currentTab = MainTab.NOTES, notesSubTab = NotesSubTab.LECTURE_SHEET, openPartId = null)
            }
        }
    }

    fun selectSitting(sitting: SittingGroup?) {
        navState.update { it.copy(selectedSitting = if (it.selectedSitting == sitting) null else sitting) }
    }

    fun updateStudySearch(query: String) {
        navState.update { it.copy(studySearch = query) }
    }

    fun toggleAdjustmentFilter(code: String) {
        navState.update {
            it.copy(selectedAdjustmentCode = if (it.selectedAdjustmentCode == code) null else code)
        }
    }

    fun toggleCompactWorksheet() {
        navState.update { it.copy(compactWorksheet = !it.compactWorksheet) }
    }

    fun togglePartCompleted(partId: String) {
        val current = uiState.value.partProgress[partId]
        viewModelScope.launch { repository.togglePartCompleted(partId, current) }
    }

    fun togglePartBookmarked(partId: String) {
        val current = uiState.value.partProgress[partId]
        viewModelScope.launch { repository.togglePartBookmarked(partId, current) }
    }

    fun setSelfTestFilter(filter: SelfTestFilter) {
        navState.update { it.copy(selfTestFilter = filter) }
    }

    fun toggleSelfTestReveal(questionNumber: Int) {
        navState.update {
            val next = if (questionNumber in it.revealedSelfTestNumbers) {
                it.revealedSelfTestNumbers - questionNumber
            } else {
                it.revealedSelfTestNumbers + questionNumber
            }
            it.copy(revealedSelfTestNumbers = next)
        }
    }

    fun setSelfTestMastered(questionNumber: Int, mastered: Boolean) {
        viewModelScope.launch { repository.setSelfTestMastered(questionNumber, mastered) }
    }

    fun resetSelfTestProgress() {
        navState.update { it.copy(revealedSelfTestNumbers = emptySet()) }
        viewModelScope.launch { repository.resetSelfTest() }
    }

    fun toggleTrapChecked(trapId: Int) {
        val checked = trapId in uiState.value.checkedTraps
        viewModelScope.launch { repository.setTrapChecked(trapId, !checked) }
    }

    fun selectDrillCategory(category: DrillCategory?) {
        navState.update {
            it.copy(
                selectedDrillCategory = category,
                drillIndex = 0,
                drillSelectedOption = null
            )
        }
    }

    fun answerDrill(optionIndex: Int, correctIndex: Int) {
        if (navState.value.drillSelectedOption != null) return
        val isCorrect = optionIndex == correctIndex
        val newStreak = if (isCorrect) navState.value.drillCurrentStreak + 1 else 0
        navState.update {
            it.copy(
                drillSelectedOption = optionIndex,
                drillCurrentStreak = newStreak
            )
        }
        val existingStats = uiState.value.drillStats
        viewModelScope.launch {
            repository.recordDrillAnswer(isCorrect, newStreak, existingStats)
        }
    }

    fun nextDrill(filteredCount: Int) {
        if (filteredCount <= 0) return
        navState.update {
            it.copy(
                drillIndex = (it.drillIndex + 1) % filteredCount,
                drillSelectedOption = null
            )
        }
    }

    fun saveLectureNote(topicId: String, content: String) {
        viewModelScope.launch { repository.saveLectureNote(topicId, content) }
    }

    fun toggleGoodQuestion(index: Int) {
        val asked = index in uiState.value.askedQuestions
        viewModelScope.launch { repository.setGoodQuestionAsked(index, !asked) }
    }

    fun toggleMcqRevealed(number: Int) {
        val revealed = number in uiState.value.revealedMcqs
        viewModelScope.launch { repository.setMcqRevealed(number, !revealed) }
    }

    fun updateGlossaryQuery(query: String) {
        navState.update { it.copy(glossaryQuery = query) }
    }

    fun toggleGlossaryExpanded(term: String) {
        navState.update {
            val next = if (term in it.expandedGlossaryTerms) {
                it.expandedGlossaryTerms - term
            } else {
                it.expandedGlossaryTerms + term
            }
            it.copy(expandedGlossaryTerms = next)
        }
    }

    fun buildExportedLectureNotes(): String {
        val state = uiState.value
        val sb = StringBuilder()
        sb.appendLine("Accounting, Chapter 4 — Class Lecture Notes")
        sb.appendLine("Completing the Accounting Cycle")
        sb.appendLine("====================================")
        sb.appendLine()
        PracticeContent.lectureTopics.forEach { topic ->
            val saved = state.lectureNotes[topic.id]?.content.orEmpty().trim()
            sb.appendLine("• ${topic.title}")
            sb.appendLine(if (saved.isNotEmpty()) saved else "(no notes yet)")
            sb.appendLine()
        }
        sb.appendLine("Questions to ask:")
        PracticeContent.goodQuestions.forEachIndexed { idx, q ->
            val mark = if (idx in state.askedQuestions) "[x]" else "[ ]"
            sb.appendLine("$mark $q")
        }
        return sb.toString().trim()
    }

    private data class Quint<A, B, C, D, E>(val a: A, val b: B, val c: C, val d: D, val e: E)

    companion object {
        fun factory(repository: StudyRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return StudyViewModel(repository) as T
                }
            }
    }
}
