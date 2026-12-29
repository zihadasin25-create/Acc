package com.example.data

enum class SittingGroup(val label: String, val whenHint: String) {
    FIRST_SITTING("First sitting", "After Ch. 3 lecture · Parts 1–4"),
    SECOND_SITTING("Second sitting", "Before Ch. 4 lecture · Parts 5–9 & Cheat sheet"),
    APPENDIX("Optional appendix", "Only if professor covers it · Part 10"),
    CLASS_REVIEW("Class & review", "Parts 11–15, Self-test & Book exercises")
}

sealed class ContentBlock {
    data class Heading(val text: String) : ContentBlock()
    data class Paragraph(val text: String) : ContentBlock()
    data class BulletList(val items: List<String>) : ContentBlock()
    data class Callout(
        val title: String? = null,
        val body: String,
        val style: CalloutStyle = CalloutStyle.INFO
    ) : ContentBlock()
    data class FlowDiagram(val steps: List<String>) : ContentBlock()
    data class SimpleTable(
        val headers: List<String>,
        val rows: List<List<String>>,
        val footer: String? = null
    ) : ContentBlock()
    data class FormulaCard(val title: String, val lines: List<String>) : ContentBlock()
    data class ActionShortcut(val label: String, val targetTab: ShortcutTarget) : ContentBlock()
}

enum class CalloutStyle { INFO, WARNING, SUCCESS }

enum class ShortcutTarget {
    WORKSHEET, STATEMENTS, CLOSING, POST_CLOSING, CLASSIFIED, SELF_TEST, TRAPS, LECTURE_SHEET, BOOK_KEY
}

data class StudyPart(
    val id: String,
    val numberLabel: String,
    val title: String,
    val subtitle: String,
    val sitting: SittingGroup,
    val pdfPages: String,
    val readMinutes: Int,
    val blocks: List<ContentBlock>
)

data class AdjustmentInfo(
    val code: String,
    val label: String,
    val detail: String
)

data class WorksheetRow(
    val account: String,
    val tbDr: String = "",
    val tbCr: String = "",
    val adjDr: String = "",
    val adjCr: String = "",
    val adjCodes: Set<String> = emptySet(),
    val atbDr: String = "",
    val atbCr: String = "",
    val isDr: String = "",
    val isCr: String = "",
    val fpDr: String = "",
    val fpCr: String = ""
)

data class StatementLine(
    val label: String,
    val amount: String,
    val isSubtotal: Boolean = false,
    val isTotal: Boolean = false,
    val isSectionHeader: Boolean = false,
    val indent: Boolean = false
)

data class JournalEntryLine(
    val account: String,
    val debit: String = "",
    val credit: String = "",
    val isIndented: Boolean = false
)

data class ClosingEntry(
    val stepNumber: Int,
    val letter: String,
    val title: String,
    val explanation: String,
    val lines: List<JournalEntryLine>
)

data class TAccountEntry(
    val ref: String,
    val amount: String
)

data class TAccount(
    val title: String,
    val debits: List<TAccountEntry>,
    val credits: List<TAccountEntry>,
    val balanceSide: String,
    val balanceAmount: String
)

data class TrialBalanceRow(
    val account: String,
    val debit: String = "",
    val credit: String = ""
)

data class SelfTestQuestion(
    val number: Int,
    val question: String,
    val answer: String,
    val hint: String
)

data class TrapItem(
    val id: Int,
    val title: String,
    val explanation: String,
    val rule: String
)

data class GlossaryTerm(
    val term: String,
    val meaning: String,
    val example: String
)

data class DrillQuestion(
    val id: String,
    val category: DrillCategory,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

enum class DrillCategory(val label: String) {
    TEMP_OR_PERM("Temp vs Permanent"),
    WORKSHEET_COL("Worksheet Column"),
    CLASSIFIED_GROUP("Classified SFP"),
    CLOSING_ORDER("Closing Order")
}

data class BookExercise(
    val title: String,
    val pdfPage: String,
    val trains: String,
    val answerSummary: String
)

data class LectureTopicTemplate(
    val id: String,
    val title: String,
    val placeholder: String
)

data class CorrectingCase(
    val title: String,
    val wrongEntry: String,
    val rightEntry: String,
    val fixEntry: String
)
