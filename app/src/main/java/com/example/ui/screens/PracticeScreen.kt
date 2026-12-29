package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CalloutStyle
import com.example.data.DrillCategory
import com.example.data.MinaFinancialData
import com.example.data.PracticeContent
import com.example.data.SelfTestQuestion
import com.example.ui.PracticeSubTab
import com.example.ui.SelfTestFilter
import com.example.ui.StudyUiState
import com.example.ui.components.CalloutCard
import com.example.ui.components.SimpleLedgerTable
import com.example.ui.theme.LedgerTheme
import com.example.ui.theme.TabularNumberBoldStyle

@Composable
fun PracticeScreen(
    uiState: StudyUiState,
    onSelectSubTab: (PracticeSubTab) -> Unit,
    onSetSelfTestFilter: (SelfTestFilter) -> Unit,
    onToggleRevealSelfTest: (Int) -> Unit,
    onSetSelfTestMastered: (Int, Boolean) -> Unit,
    onResetSelfTest: () -> Unit,
    onSelectDrillCategory: (DrillCategory?) -> Unit,
    onAnswerDrill: (Int, Int) -> Unit,
    onNextDrill: (Int) -> Unit,
    onToggleTrap: (Int) -> Unit,
    onToggleMcq: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeTab = uiState.nav.practiceSubTab

    Column(modifier = modifier.fillMaxSize()) {
        Surface(color = MaterialTheme.colorScheme.surface, tonalElevation = 1.dp) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Practice & Checks",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${uiState.masteredSelfTests.size}/13 self-test · ${uiState.checkedTraps.size}/6 traps checked",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (activeTab == PracticeSubTab.SELF_TEST && uiState.masteredSelfTests.isNotEmpty()) {
                        IconButton(
                            onClick = onResetSelfTest,
                            modifier = Modifier.testTag("reset_selftest_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = stringResource(R.string.content_desc_reset_progress),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
                ScrollableTabRow(
                    selectedTabIndex = activeTab.ordinal,
                    edgePadding = 12.dp,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary,
                    divider = { HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant) }
                ) {
                    PracticeSubTab.entries.forEach { tab ->
                        Tab(
                            selected = tab == activeTab,
                            onClick = { onSelectSubTab(tab) },
                            text = { Text(tab.label, style = MaterialTheme.typography.labelLarge) },
                            modifier = Modifier.testTag("practice_tab_${tab.name.lowercase()}")
                        )
                    }
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            when (activeTab) {
                PracticeSubTab.SELF_TEST -> SelfTestPane(
                    uiState = uiState,
                    onFilter = onSetSelfTestFilter,
                    onToggleReveal = onToggleRevealSelfTest,
                    onSetMastered = onSetSelfTestMastered
                )
                PracticeSubTab.DRILLS -> DrillsPane(
                    uiState = uiState,
                    onSelectCategory = onSelectDrillCategory,
                    onAnswer = onAnswerDrill,
                    onNext = onNextDrill
                )
                PracticeSubTab.TRAPS -> TrapsPane(
                    checkedTraps = uiState.checkedTraps,
                    onToggleTrap = onToggleTrap
                )
                PracticeSubTab.BOOK_KEY -> BookKeyPane(
                    revealedMcqs = uiState.revealedMcqs,
                    onToggleMcq = onToggleMcq
                )
            }
        }
    }
}

@Composable
private fun SelfTestPane(
    uiState: StudyUiState,
    onFilter: (SelfTestFilter) -> Unit,
    onToggleReveal: (Int) -> Unit,
    onSetMastered: (Int, Boolean) -> Unit
) {
    val filter = uiState.nav.selfTestFilter
    val mastered = uiState.masteredSelfTests
    val revealed = uiState.nav.revealedSelfTestNumbers

    val itemsList = remember(filter, mastered) {
        PracticeContent.selfTestQuestions.filter { q ->
            when (filter) {
                SelfTestFilter.ALL -> true
                SelfTestFilter.UNMASTERED -> q.number !in mastered
                SelfTestFilter.MASTERED -> q.number in mastered
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SelfTestFilter.entries.forEach { f ->
                    FilterChip(
                        selected = filter == f,
                        onClick = { onFilter(f) },
                        label = { Text(f.label) },
                        modifier = Modifier.testTag("selftest_filter_${f.name.lowercase()}")
                    )
                }
            }
        }

        if (itemsList.isEmpty()) {
            item {
                CalloutCard(
                    title = "All caught up!",
                    body = if (filter == SelfTestFilter.UNMASTERED) "You've mastered all 13 self-test questions." else "Reveal a question and tap \"Got it\" to track mastered cards here.",
                    style = CalloutStyle.SUCCESS
                )
            }
        } else {
            items(itemsList, key = { it.number }) { q ->
                SelfTestCard(
                    question = q,
                    isRevealed = q.number in revealed,
                    isMastered = q.number in mastered,
                    onToggleReveal = { onToggleReveal(q.number) },
                    onSetMastered = { onSetMastered(q.number, it) }
                )
            }
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun SelfTestCard(
    question: SelfTestQuestion,
    isRevealed: Boolean,
    isMastered: Boolean,
    onToggleReveal: () -> Unit,
    onSetMastered: (Boolean) -> Unit
) {
    val ext = LedgerTheme.extended
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("selftest_card_${question.number}"),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = 1.dp,
            color = if (isMastered) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
        )
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (isMastered) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = if (isMastered) "Q${question.number} · Mastered" else "Q${question.number}",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isMastered) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                IconButton(
                    onClick = onToggleReveal,
                    modifier = Modifier.testTag("reveal_selftest_${question.number}")
                ) {
                    Icon(
                        imageVector = if (isRevealed) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        contentDescription = if (isRevealed) "Hide answer" else "Show answer",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
            Text(
                text = question.question,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Hint: ${question.hint}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            AnimatedVisibility(visible = isRevealed) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.small,
                        color = ext.successBg,
                        border = BorderStroke(1.dp, ext.successBorder)
                    ) {
                        Text(
                            text = question.answer,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onSetMastered(false) },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("review_again_${question.number}")
                        ) {
                            Text("Review again")
                        }
                        Button(
                            onClick = { onSetMastered(true) },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("got_it_${question.number}")
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Got it")
                        }
                    }
                }
            }

            if (!isRevealed) {
                OutlinedButton(
                    onClick = onToggleReveal,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text("Tap to reveal answer")
                }
            }
        }
    }
}

@Composable
private fun DrillsPane(
    uiState: StudyUiState,
    onSelectCategory: (DrillCategory?) -> Unit,
    onAnswer: (Int, Int) -> Unit,
    onNext: (Int) -> Unit
) {
    val ext = LedgerTheme.extended
    val selectedCategory = uiState.nav.selectedDrillCategory
    val filtered = remember(selectedCategory) {
        PracticeContent.drillBank.filter { selectedCategory == null || it.category == selectedCategory }
    }
    val safeIndex = uiState.nav.drillIndex.coerceIn(0, (filtered.size - 1).coerceAtLeast(0))
    val current = filtered.getOrNull(safeIndex)
    val selectedOption = uiState.nav.drillSelectedOption
    val stats = uiState.drillStats

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    StatBadge("Answered", stats.totalAnswered.toString())
                    StatBadge("Accuracy", if (stats.totalAnswered == 0) "—" else "${(stats.totalCorrect * 100 / stats.totalAnswered)}%")
                    StatBadge("Streak", uiState.nav.drillCurrentStreak.toString())
                    StatBadge("Best", stats.bestStreak.toString())
                }
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { onSelectCategory(null) },
                    label = { Text("All") }
                )
                DrillCategory.entries.forEach { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { onSelectCategory(cat) },
                        label = { Text(cat.label) }
                    )
                }
            }
        }

        if (current != null) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = current.category.label.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = "${safeIndex + 1} / ${filtered.size}",
                                style = TabularNumberBoldStyle,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = current.prompt,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary
                        )

                        current.options.forEachIndexed { idx, opt ->
                            val isPicked = selectedOption == idx
                            val isCorrect = idx == current.correctIndex
                            val bg = when {
                                selectedOption == null -> MaterialTheme.colorScheme.surface
                                isCorrect -> ext.successBg
                                isPicked -> MaterialTheme.colorScheme.errorContainer
                                else -> MaterialTheme.colorScheme.surface
                            }
                            val border = when {
                                selectedOption == null -> MaterialTheme.colorScheme.outline
                                isCorrect -> ext.successBorder
                                isPicked -> MaterialTheme.colorScheme.error
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("drill_option_$idx")
                                    .clickable(enabled = selectedOption == null) {
                                        onAnswer(idx, current.correctIndex)
                                    },
                                shape = MaterialTheme.shapes.small,
                                color = bg,
                                border = BorderStroke(1.2.dp, border)
                            ) {
                                Text(
                                    text = opt,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = if (selectedOption != null && (isCorrect || isPicked)) FontWeight.SemiBold else FontWeight.Normal
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp)
                                )
                            }
                        }

                        if (selectedOption != null) {
                            val gotRight = selectedOption == current.correctIndex
                            CalloutCard(
                                title = if (gotRight) "Correct!" else "Not quite",
                                body = current.explanation,
                                style = if (gotRight) CalloutStyle.SUCCESS else CalloutStyle.WARNING
                            )
                            Button(
                                onClick = { onNext(filtered.size) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("drill_next_button")
                            ) {
                                Text("Next Question")
                            }
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun StatBadge(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun TrapsPane(
    checkedTraps: Set<Int>,
    onToggleTrap: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "6 exam traps from Part 12 — tap to check each one off once you're confident.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        items(PracticeContent.trapsToWatch, key = { it.id }) { trap ->
            val checked = trap.id in checkedTraps
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("trap_card_${trap.id}")
                    .clickable { onToggleTrap(trap.id) },
                shape = MaterialTheme.shapes.medium,
                color = if (checked) LedgerTheme.extended.successBg else LedgerTheme.extended.warningBg,
                border = BorderStroke(
                    1.dp,
                    if (checked) LedgerTheme.extended.successBorder else LedgerTheme.extended.warningBorder
                )
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Checkbox(
                        checked = checked,
                        onCheckedChange = { onToggleTrap(trap.id) },
                        modifier = Modifier.testTag("trap_checkbox_${trap.id}")
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "${trap.id}. ${trap.title}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = trap.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Rule: ${trap.rule}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        item {
            Text(
                text = "Worked Correcting Entries (Part 8)",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        item {
            SimpleLedgerTable(
                headers = listOf("Case", "Wrong", "Right", "Fix"),
                rows = PracticeContent.correctingCases.map {
                    listOf(it.title, it.wrongEntry, it.rightEntry, it.fixEntry)
                }
            )
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BookKeyPane(
    revealedMcqs: Set<Int>,
    onToggleMcq: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            CalloutCard(
                title = "Note on answers",
                body = "Your PDF copy has no answers behind the \"Solution\" buttons, so these are the worked answers from the notes.",
                style = CalloutStyle.INFO
            )
        }
        items(PracticeContent.bookExercises, key = { it.title }) { ex ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(ex.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                        Text(ex.pdfPage, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                    }
                    Text("Trains: ${ex.trains}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Text(ex.answerSummary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }
        item {
            Text(
                text = "Multiple-choice key (tap to reveal)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
        item {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PracticeContent.mcqAnswerKey.forEach { (num, ans) ->
                    val revealed = num in revealedMcqs
                    Surface(
                        modifier = Modifier
                            .width(74.dp)
                            .height(48.dp)
                            .testTag("mcq_chip_$num")
                            .clickable { onToggleMcq(num) },
                        shape = MaterialTheme.shapes.small,
                        color = if (revealed) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            1.dp,
                            if (revealed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = if (revealed) "$num. ${ans.uppercase()}" else "$num. ?",
                                style = TabularNumberBoldStyle,
                                color = if (revealed) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
        item {
            Text(
                text = "Yazici Advertising (Book Example, in ₺)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        item {
            SimpleLedgerTable(
                headers = listOf("Item", "Amounts"),
                rows = MinaFinancialData.yaziciRows.map { listOf(it.first, it.second) }
            )
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}
