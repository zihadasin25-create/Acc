package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CalloutStyle
import com.example.data.PracticeContent
import com.example.ui.NotesSubTab
import com.example.ui.StudyUiState
import com.example.ui.components.CalloutCard
import com.example.ui.components.FormulaHeroCard
import com.example.ui.components.SimpleLedgerTable

@Composable
fun NotesScreen(
    uiState: StudyUiState,
    onSelectSubTab: (NotesSubTab) -> Unit,
    onSaveNote: (String, String) -> Unit,
    onToggleGoodQuestion: (Int) -> Unit,
    onGlossaryQueryChange: (String) -> Unit,
    onToggleGlossaryExpanded: (String) -> Unit,
    onBuildExportText: () -> String,
    modifier: Modifier = Modifier
) {
    val activeTab = uiState.nav.notesSubTab
    val context = LocalContext.current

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
                            text = "Cheat Sheet & Notes",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Quick reference, class sheet & glossary",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (activeTab == NotesSubTab.LECTURE_SHEET) {
                        IconButton(
                            onClick = {
                                val text = onBuildExportText()
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_SUBJECT, "Accounting Ch. 4 Lecture Notes")
                                    putExtra(Intent.EXTRA_TEXT, text)
                                }
                                context.startActivity(Intent.createChooser(intent, "Share lecture notes"))
                            },
                            modifier = Modifier.testTag("share_lecture_notes_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = stringResource(R.string.content_desc_share_notes),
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
                    NotesSubTab.entries.forEach { tab ->
                        Tab(
                            selected = tab == activeTab,
                            onClick = { onSelectSubTab(tab) },
                            text = { Text(tab.label, style = MaterialTheme.typography.labelLarge) },
                            modifier = Modifier.testTag("notes_tab_${tab.name.lowercase()}")
                        )
                    }
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            when (activeTab) {
                NotesSubTab.CHEAT_SHEET -> CheatSheetPane()
                NotesSubTab.LECTURE_SHEET -> LectureSheetPane(
                    uiState = uiState,
                    onSaveNote = onSaveNote,
                    onToggleGoodQuestion = onToggleGoodQuestion
                )
                NotesSubTab.GLOSSARY -> GlossaryPane(
                    query = uiState.nav.glossaryQuery,
                    expandedTerms = uiState.nav.expandedGlossaryTerms,
                    onQueryChange = onGlossaryQueryChange,
                    onToggleExpanded = onToggleGlossaryExpanded
                )
            }
        }
    }
}

@Composable
private fun CheatSheetPane() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            FormulaHeroCard(
                title = "Close with R – E – I – D",
                lines = listOf(
                    "R · Revenues → Income Summary",
                    "E · Expenses → Income Summary",
                    "I · Income Summary → Retained Earnings",
                    "D · Dividends → Retained Earnings",
                    "",
                    "New RE = Old RE + Net income − Dividends"
                )
            )
        }
        item {
            Text(
                text = "Key terms in plain English",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
        item {
            SimpleLedgerTable(
                headers = listOf("Word", "Very simple meaning"),
                rows = PracticeContent.glossaryTerms.map { listOf(it.term, it.meaning) }
            )
        }
        item {
            Text(
                text = "The 9-step accounting cycle",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        item {
            SimpleLedgerTable(
                headers = listOf("Step", "Action", "When"),
                rows = listOf(
                    listOf("1", "Analyze business transactions", "Daily"),
                    listOf("2", "Journalize transactions", "Daily"),
                    listOf("3", "Post to ledger accounts", "Daily"),
                    listOf("4", "Prepare trial balance", "Period end"),
                    listOf("5", "Journalize & post adjusting entries", "Period end"),
                    listOf("6", "Prepare adjusted trial balance", "Period end"),
                    listOf("7", "Prepare financial statements", "Period end"),
                    listOf("8", "Journalize & post closing entries", "Yearly"),
                    listOf("9", "Prepare post-closing trial balance", "Yearly")
                ),
                footer = "3 trial balances (steps 4, 6, 9) · 3 journalizing steps (steps 2, 5, 8)."
            )
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun LectureSheetPane(
    uiState: StudyUiState,
    onSaveNote: (String, String) -> Unit,
    onToggleGoodQuestion: (Int) -> Unit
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
                title = "Part 15 · Write during class",
                body = "Your notes save automatically on this device. Tap Share above to export them as plain text.",
                style = CalloutStyle.INFO
            )
        }
        items(PracticeContent.lectureTopics, key = { it.id }) { topic ->
            val persisted = uiState.lectureNotes[topic.id]?.content.orEmpty()
            var draft by remember(topic.id) { mutableStateOf(persisted) }

            LaunchedEffect(persisted) {
                if (draft != persisted && persisted.isNotEmpty() && draft.isEmpty()) {
                    draft = persisted
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = topic.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f)
                        )
                        if (draft.isNotEmpty()) {
                            IconButton(
                                onClick = {
                                    draft = ""
                                    onSaveNote(topic.id, "")
                                },
                                modifier = Modifier.testTag("clear_note_${topic.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.DeleteOutline,
                                    contentDescription = stringResource(R.string.content_desc_clear_note),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    OutlinedTextField(
                        value = draft,
                        onValueChange = {
                            draft = it
                            onSaveNote(topic.id, it)
                        },
                        placeholder = { Text(topic.placeholder, style = MaterialTheme.typography.bodySmall) },
                        minLines = 2,
                        maxLines = 6,
                        shape = MaterialTheme.shapes.small,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.secondary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("lecture_note_input_${topic.id}")
                    )
                }
            }
        }
        item {
            Text(
                text = "Good questions you can ask",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    PracticeContent.goodQuestions.forEachIndexed { idx, q ->
                        val asked = idx in uiState.askedQuestions
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onToggleGoodQuestion(idx) }
                                .padding(horizontal = 4.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = asked,
                                onCheckedChange = { onToggleGoodQuestion(idx) },
                                modifier = Modifier.testTag("good_question_check_$idx")
                            )
                            Text(
                                text = q,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (asked) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun GlossaryPane(
    query: String,
    expandedTerms: Set<String>,
    onQueryChange: (String) -> Unit,
    onToggleExpanded: (String) -> Unit
) {
    val filtered = remember(query) {
        val q = query.trim()
        PracticeContent.glossaryTerms.filter {
            q.isEmpty() ||
                it.term.contains(q, ignoreCase = true) ||
                it.meaning.contains(q, ignoreCase = true) ||
                it.example.contains(q, ignoreCase = true)
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                placeholder = { Text("Search glossary...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = stringResource(R.string.content_desc_search)) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(Icons.Default.Close, contentDescription = stringResource(R.string.content_desc_clear_search))
                        }
                    }
                },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("glossary_search_input")
            )
        }

        items(filtered, key = { it.term }) { item ->
            val expanded = item.term in expandedTerms
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("glossary_item_${item.term.lowercase().replace(' ', '_')}")
                    .clickable { onToggleExpanded(item.term) },
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.term,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Icon(
                            imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = stringResource(
                                if (expanded) R.string.content_desc_collapse else R.string.content_desc_expand
                            ),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = item.meaning,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    AnimatedVisibility(visible = expanded) {
                        Text(
                            text = item.example,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}
