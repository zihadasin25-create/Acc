package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.TableChart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.Chapter4Content
import com.example.ui.screens.NotesScreen
import com.example.ui.screens.PartDetailScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.StudyScreen
import com.example.ui.screens.WorksheetLabScreen

@Composable
fun LedgerApp(viewModel: StudyViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val currentTab = uiState.nav.currentTab
    val openPart = uiState.nav.openPartId?.let { id ->
        Chapter4Content.parts.firstOrNull { it.id == id }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val useRail = maxWidth >= 600.dp

        if (useRail) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            ) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary
                ) {
                    MainTab.entries.forEach { tab ->
                        val selected = tab == currentTab && openPart == null
                        NavigationRailItem(
                            selected = selected,
                            onClick = { viewModel.selectTab(tab) },
                            icon = {
                                Icon(
                                    imageVector = tabIcon(tab, selected),
                                    contentDescription = tab.label
                                )
                            },
                            label = { Text(tab.label) },
                            modifier = Modifier.testTag("nav_rail_${tab.name.lowercase()}")
                        )
                    }
                }
                Box(modifier = Modifier.weight(1f)) {
                    AppContent(
                        uiState = uiState,
                        openPart = openPart,
                        viewModel = viewModel
                    )
                }
            }
        } else {
            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    if (openPart == null) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 4.dp
                        ) {
                            MainTab.entries.forEach { tab ->
                                val selected = tab == currentTab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(tab) },
                                    icon = {
                                        Icon(
                                            imageVector = tabIcon(tab, selected),
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                    ),
                                    modifier = Modifier.testTag("nav_bar_${tab.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    AppContent(
                        uiState = uiState,
                        openPart = openPart,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Composable
private fun AppContent(
    uiState: StudyUiState,
    openPart: com.example.data.StudyPart?,
    viewModel: StudyViewModel
) {
    if (openPart != null) {
        val progress = uiState.partProgress[openPart.id]
        PartDetailScreen(
            part = openPart,
            isCompleted = progress?.isCompleted == true,
            isBookmarked = progress?.isBookmarked == true,
            onBack = viewModel::closePart,
            onToggleComplete = { viewModel.togglePartCompleted(openPart.id) },
            onToggleBookmark = { viewModel.togglePartBookmarked(openPart.id) },
            onOpenPart = viewModel::openPart,
            onShortcut = viewModel::navigateShortcut
        )
    } else {
        when (uiState.nav.currentTab) {
            MainTab.STUDY -> StudyScreen(
                uiState = uiState,
                onOpenPart = viewModel::openPart,
                onSelectSitting = viewModel::selectSitting,
                onSearchChange = viewModel::updateStudySearch,
                onToggleBookmark = viewModel::togglePartBookmarked,
                onJumpToWorksheet = { viewModel.selectTab(MainTab.WORKSHEET) }
            )
            MainTab.WORKSHEET -> WorksheetLabScreen(
                uiState = uiState,
                onSelectSubTab = viewModel::selectWorksheetSubTab,
                onToggleAdjustment = viewModel::toggleAdjustmentFilter,
                onToggleCompact = viewModel::toggleCompactWorksheet
            )
            MainTab.PRACTICE -> PracticeScreen(
                uiState = uiState,
                onSelectSubTab = viewModel::selectPracticeSubTab,
                onSetSelfTestFilter = viewModel::setSelfTestFilter,
                onToggleRevealSelfTest = viewModel::toggleSelfTestReveal,
                onSetSelfTestMastered = viewModel::setSelfTestMastered,
                onResetSelfTest = viewModel::resetSelfTestProgress,
                onSelectDrillCategory = viewModel::selectDrillCategory,
                onAnswerDrill = viewModel::answerDrill,
                onNextDrill = viewModel::nextDrill,
                onToggleTrap = viewModel::toggleTrapChecked,
                onToggleMcq = viewModel::toggleMcqRevealed
            )
            MainTab.NOTES -> NotesScreen(
                uiState = uiState,
                onSelectSubTab = viewModel::selectNotesSubTab,
                onSaveNote = viewModel::saveLectureNote,
                onToggleGoodQuestion = viewModel::toggleGoodQuestion,
                onGlossaryQueryChange = viewModel::updateGlossaryQuery,
                onToggleGlossaryExpanded = viewModel::toggleGlossaryExpanded,
                onBuildExportText = viewModel::buildExportedLectureNotes
            )
        }
    }
}

private fun tabIcon(tab: MainTab, selected: Boolean): ImageVector = when (tab) {
    MainTab.STUDY -> if (selected) Icons.Filled.Book else Icons.Outlined.Book
    MainTab.WORKSHEET -> if (selected) Icons.Filled.TableChart else Icons.Outlined.TableChart
    MainTab.PRACTICE -> if (selected) Icons.Filled.Quiz else Icons.Outlined.Quiz
    MainTab.NOTES -> if (selected) Icons.Filled.EditNote else Icons.Outlined.EditNote
}
