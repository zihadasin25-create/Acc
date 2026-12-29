package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DensityMedium
import androidx.compose.material.icons.outlined.DensitySmall
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CalloutStyle
import com.example.data.ClosingEntry
import com.example.data.MinaFinancialData
import com.example.data.WorksheetRow
import com.example.ui.StudyUiState
import com.example.ui.WorksheetSubTab
import com.example.ui.components.CalloutCard
import com.example.ui.components.DoubleUnderline
import com.example.ui.components.FinancialStatementCard
import com.example.ui.components.FlowDiagramStrip
import com.example.ui.components.TAccountCard
import com.example.ui.theme.LedgerTheme
import com.example.ui.theme.TabularNumberBoldStyle
import com.example.ui.theme.TabularNumberStyle

@Composable
fun WorksheetLabScreen(
    uiState: StudyUiState,
    onSelectSubTab: (WorksheetSubTab) -> Unit,
    onToggleAdjustment: (String) -> Unit,
    onToggleCompact: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeSubTab = uiState.nav.worksheetSubTab

    Column(modifier = modifier.fillMaxSize()) {
        // Sub-tab header
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 1.dp
        ) {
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
                            text = "Mina's Design Studio",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Month ended September 30 · All figures in €",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (activeSubTab == WorksheetSubTab.WORKSHEET) {
                        IconButton(
                            onClick = onToggleCompact,
                            modifier = Modifier.testTag("worksheet_density_toggle")
                        ) {
                            Icon(
                                imageVector = if (uiState.nav.compactWorksheet) Icons.Outlined.DensityMedium else Icons.Outlined.DensitySmall,
                                contentDescription = stringResource(R.string.content_desc_rotate_hint),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
                ScrollableTabRow(
                    selectedTabIndex = activeSubTab.ordinal,
                    edgePadding = 12.dp,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary,
                    divider = { HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant) }
                ) {
                    WorksheetSubTab.entries.forEach { tab ->
                        Tab(
                            selected = tab == activeSubTab,
                            onClick = { onSelectSubTab(tab) },
                            text = {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            modifier = Modifier.testTag("worksheet_tab_${tab.name.lowercase()}")
                        )
                    }
                }
            }
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            when (activeSubTab) {
                WorksheetSubTab.WORKSHEET -> TenColumnWorksheetPane(
                    selectedAdj = uiState.nav.selectedAdjustmentCode,
                    compact = uiState.nav.compactWorksheet,
                    onToggleAdj = onToggleAdjustment
                )
                WorksheetSubTab.STATEMENTS -> StatementsPane()
                WorksheetSubTab.CLOSING -> ClosingEntriesPane()
                WorksheetSubTab.POST_CLOSING -> PostClosingPane()
                WorksheetSubTab.CLASSIFIED -> ClassifiedSfpPane()
            }
        }
    }
}

@Composable
private fun TenColumnWorksheetPane(
    selectedAdj: String?,
    compact: Boolean,
    onToggleAdj: (String) -> Unit
) {
    val ext = LedgerTheme.extended
    val accountWidth: Dp = if (compact) 128.dp else 160.dp
    val colWidth: Dp = if (compact) 58.dp else 72.dp
    val rowVPad: Dp = if (compact) 5.dp else 8.dp
    val hScroll = rememberScrollState()

    val selectedAdjInfo = MinaFinancialData.adjustmentsLegend.firstOrNull { it.code == selectedAdj }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 960.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Highlight adjusting entry (a–g)",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    MinaFinancialData.adjustmentsLegend.forEach { info ->
                        FilterChip(
                            selected = selectedAdj == info.code,
                            onClick = { onToggleAdj(info.code) },
                            label = { Text("(${info.code}) ${info.label}") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ext.highlightRow,
                                selectedLabelColor = MaterialTheme.colorScheme.onSurface
                            ),
                            modifier = Modifier.testTag("adj_chip_${info.code}")
                        )
                    }
                }
                if (selectedAdjInfo != null) {
                    CalloutCard(
                        title = "Adjustment (${selectedAdjInfo.code}): ${selectedAdjInfo.label}",
                        body = selectedAdjInfo.detail,
                        style = CalloutStyle.WARNING
                    )
                } else {
                    Text(
                        text = "Swipe horizontally across the numbers. The account column stays pinned.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    // Pinned left Account column
                    Column(
                        modifier = Modifier
                            .width(accountWidth)
                            .background(MaterialTheme.colorScheme.surface)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .background(ext.tableHeaderBg)
                                .padding(horizontal = 8.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Text(
                                text = "Account",
                                style = MaterialTheme.typography.labelLarge,
                                color = ext.tableHeaderInk
                            )
                        }
                        MinaFinancialData.worksheetRows.forEachIndexed { idx, row ->
                            val isHighlighted = selectedAdj != null && selectedAdj in row.adjCodes
                            val bg = when {
                                isHighlighted -> ext.highlightRow
                                idx % 2 == 1 -> ext.tableAltRow
                                else -> MaterialTheme.colorScheme.surface
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(if (row.adjCr.contains('\n')) 46.dp else 34.dp + rowVPad)
                                    .background(bg)
                                    .padding(horizontal = 8.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Text(
                                    text = row.account,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Medium
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                        SummaryAccountCell("Totals", ext.tableAltRow, true)
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        SummaryAccountCell("Net income", ext.successBg, true)
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        SummaryAccountCell("Totals (balanced)", ext.tableHeaderBg.copy(alpha = 0.08f), true)
                    }

                    // Thin vertical divider separating sticky column
                    Box(
                        modifier = Modifier
                            .width(1.5.dp)
                            .background(ext.ledgerRule)
                    )

                    // Scrollable 10 numeric columns
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .horizontalScroll(hScroll)
                    ) {
                        // Group headers row
                        Row(
                            modifier = Modifier
                                .height(26.dp)
                                .background(ext.tableHeaderBg)
                        ) {
                            GroupHeader("Trial Balance", colWidth * 2)
                            GroupHeader("Adjustments", colWidth * 2)
                            GroupHeader("Adjusted T.B.", colWidth * 2)
                            GroupHeader("Income Stmt", colWidth * 2)
                            GroupHeader("Fin. Position", colWidth * 2)
                        }
                        // Dr / Cr sub-headers row
                        Row(
                            modifier = Modifier
                                .height(24.dp)
                                .background(ext.tableHeaderBg.copy(alpha = 0.92f))
                        ) {
                            repeat(5) {
                                SubHeader("Dr", colWidth)
                                SubHeader("Cr", colWidth)
                            }
                        }
                        MinaFinancialData.worksheetRows.forEachIndexed { idx, row ->
                            val isHighlighted = selectedAdj != null && selectedAdj in row.adjCodes
                            val bg = when {
                                isHighlighted -> ext.highlightRow
                                idx % 2 == 1 -> ext.tableAltRow
                                else -> MaterialTheme.colorScheme.surface
                            }
                            val h = if (row.adjCr.contains('\n')) 46.dp else 34.dp + rowVPad
                            WorksheetNumericRow(row = row, colWidth = colWidth, rowHeight = h, bg = bg, bold = false)
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                        WorksheetNumericRow(MinaFinancialData.worksheetTotals, colWidth, 38.dp, ext.tableAltRow, bold = true)
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        WorksheetNumericRow(MinaFinancialData.worksheetNetIncome, colWidth, 38.dp, ext.successBg, bold = true)
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        WorksheetNumericRow(MinaFinancialData.worksheetBalancedTotals, colWidth, 38.dp, ext.tableHeaderBg.copy(alpha = 0.08f), bold = true)
                    }
                }
            }
        }

        item {
            CalloutCard(
                title = "Balancing rule",
                body = "Net income (€2,420) goes in Income Statement Debit (1,780 + 2,420 = 4,200) and Financial Position Credit (14,330 + 2,420 = 16,750). Remember: you still must journalize and post the adjusting entries!",
                style = CalloutStyle.INFO
            )
        }

        item {
            Text(
                text = "All 7 adjusting entries",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    MinaFinancialData.adjustmentsLegend.forEach { info ->
                        val active = selectedAdj == info.code
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (active) ext.highlightRow else MaterialTheme.colorScheme.surface)
                                .clickable { onToggleAdj(info.code) }
                                .padding(horizontal = 8.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = "(${info.code})",
                                    style = TabularNumberBoldStyle,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = info.label,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = info.detail,
                                    style = TabularNumberStyle,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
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
private fun SummaryAccountCell(text: String, bg: androidx.compose.ui.graphics.Color, bold: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(38.dp)
            .background(bg)
            .padding(horizontal = 8.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal
            ),
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun GroupHeader(title: String, width: Dp) {
    val ext = LedgerTheme.extended
    Box(
        modifier = Modifier
            .width(width)
            .height(26.dp)
            .padding(horizontal = 2.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = ext.tableHeaderInk,
            maxLines = 1
        )
    }
}

@Composable
private fun SubHeader(title: String, width: Dp) {
    val ext = LedgerTheme.extended
    Box(
        modifier = Modifier
            .width(width)
            .height(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            color = ext.tableHeaderInk.copy(alpha = 0.85f)
        )
    }
}

@Composable
private fun WorksheetNumericRow(
    row: WorksheetRow,
    colWidth: Dp,
    rowHeight: Dp,
    bg: androidx.compose.ui.graphics.Color,
    bold: Boolean
) {
    Row(
        modifier = Modifier
            .height(rowHeight)
            .background(bg),
        verticalAlignment = Alignment.CenterVertically
    ) {
        NumCell(row.tbDr, colWidth, bold, isDebit = true)
        NumCell(row.tbCr, colWidth, bold, isDebit = false)
        NumCell(row.adjDr, colWidth, bold, isDebit = true)
        NumCell(row.adjCr, colWidth, bold, isDebit = false)
        NumCell(row.atbDr, colWidth, bold, isDebit = true)
        NumCell(row.atbCr, colWidth, bold, isDebit = false)
        NumCell(row.isDr, colWidth, bold, isDebit = true)
        NumCell(row.isCr, colWidth, bold, isDebit = false)
        NumCell(row.fpDr, colWidth, bold, isDebit = true)
        NumCell(row.fpCr, colWidth, bold, isDebit = false)
    }
}

@Composable
private fun NumCell(value: String, width: Dp, bold: Boolean, isDebit: Boolean) {
    val ext = LedgerTheme.extended
    Box(
        modifier = Modifier
            .width(width)
            .padding(horizontal = 4.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        if (value.isNotEmpty()) {
            Text(
                text = value,
                style = (if (bold) TabularNumberBoldStyle else TabularNumberStyle),
                color = if (bold) {
                    if (isDebit) ext.debitInk else ext.creditInk
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                textAlign = TextAlign.End
            )
        }
    }
}

@Composable
private fun StatementsPane() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "How the three statements connect",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                FlowDiagramStrip(
                    steps = listOf(
                        "Income stmt → 2,420",
                        "Retained earnings → 1,820",
                        "Financial position → 16,050"
                    )
                )
            }
        }
        item {
            FinancialStatementCard(
                title = "Income Statement",
                subtitle = "Mina's Design Studio · Month ended September 30",
                lines = MinaFinancialData.incomeStatementLines
            )
        }
        item {
            FinancialStatementCard(
                title = "Retained Earnings Statement",
                subtitle = "Mina's Design Studio · Month ended September 30",
                lines = MinaFinancialData.retainedEarningsLines
            )
        }
        item {
            CalloutCard(
                title = "New rules note: IFRS 18",
                body = "IFRS 18 applies to annual periods starting on or after 1 January 2027. It mainly changes the layout of the income statement. Ask your professor which layout your course uses.",
                style = CalloutStyle.WARNING
            )
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun ClosingEntriesPane() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            CalloutCard(
                title = "Memory trick: R – E – I – D",
                body = "Close temporary accounts in exact order: Revenues → Expenses → Income Summary → Dividends. Never close assets, liabilities, Share capital, or Retained earnings.",
                style = CalloutStyle.SUCCESS
            )
        }
        MinaFinancialData.closingEntries.forEach { entry ->
            item {
                ClosingEntryCard(entry = entry)
            }
        }
        item {
            Text(
                text = "Resulting T-Accounts",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        item {
            TAccountCard(tAccount = MinaFinancialData.incomeSummaryTAccount)
        }
        item {
            TAccountCard(tAccount = MinaFinancialData.retainedEarningsTAccount)
        }
        item {
            CalloutCard(
                body = "With a net loss, step 3 is reversed: debit Retained Earnings and credit Income Summary. To close any account, enter its balance on the opposite side — do not double it.",
                style = CalloutStyle.WARNING
            )
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun ClosingEntryCard(entry: ClosingEntry) {
    val ext = LedgerTheme.extended
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = entry.letter,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
                Column {
                    Text(
                        text = "Step (${entry.stepNumber}) · ${entry.title}",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = entry.explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Row(modifier = Modifier.fillMaxWidth()) {
                Text("Account", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
                Text("Debit", style = MaterialTheme.typography.labelSmall, color = ext.debitInk, textAlign = TextAlign.End, modifier = Modifier.width(68.dp))
                Text("Credit", style = MaterialTheme.typography.labelSmall, color = ext.creditInk, textAlign = TextAlign.End, modifier = Modifier.width(68.dp))
            }
            entry.lines.forEach { line ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = line.account,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = if (line.isIndented) 18.dp else 0.dp)
                    )
                    Text(
                        text = line.debit,
                        style = TabularNumberStyle,
                        color = ext.debitInk,
                        textAlign = TextAlign.End,
                        modifier = Modifier.width(68.dp)
                    )
                    Text(
                        text = line.credit,
                        style = TabularNumberStyle,
                        color = ext.creditInk,
                        textAlign = TextAlign.End,
                        modifier = Modifier.width(68.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun PostClosingPane() {
    val ext = LedgerTheme.extended
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "After closing, only permanent accounts remain because every revenue, expense, Dividend, and Income Summary balance is zero.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(ext.tableHeaderBg)
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Post-Closing Trial Balance", style = MaterialTheme.typography.titleMedium, color = ext.tableHeaderInk)
                        Text("Mina's Design Studio · September 30", style = MaterialTheme.typography.bodySmall, color = ext.tableHeaderInk.copy(alpha = 0.8f))
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(ext.tableAltRow)
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text("Account", style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1f))
                        Text("Debit", style = MaterialTheme.typography.labelLarge, color = ext.debitInk, textAlign = TextAlign.End, modifier = Modifier.width(74.dp))
                        Text("Credit", style = MaterialTheme.typography.labelLarge, color = ext.creditInk, textAlign = TextAlign.End, modifier = Modifier.width(74.dp))
                    }
                    MinaFinancialData.postClosingTrialBalance.forEachIndexed { idx, row ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(if (idx % 2 == 1) ext.tableAltRow.copy(alpha = 0.6f) else MaterialTheme.colorScheme.surface)
                                .padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(row.account, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                            Text(row.debit, style = TabularNumberStyle, color = ext.debitInk, textAlign = TextAlign.End, modifier = Modifier.width(74.dp))
                            Text(row.credit, style = TabularNumberStyle, color = ext.creditInk, textAlign = TextAlign.End, modifier = Modifier.width(74.dp))
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(ext.highlightRow.copy(alpha = 0.55f))
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Totals", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                        Text("€16,150", style = TabularNumberBoldStyle, color = ext.debitInk, textAlign = TextAlign.End, modifier = Modifier.width(74.dp))
                        Text("€16,150", style = TabularNumberBoldStyle, color = ext.creditInk, textAlign = TextAlign.End, modifier = Modifier.width(74.dp))
                    }
                    DoubleUnderline(modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp))
                    Spacer(modifier = Modifier.height(6.dp))
                }
            }
        }
        item {
            CalloutCard(
                title = "Limitation to remember",
                body = "Like any trial balance, it cannot catch a transaction that was never recorded, or one recorded twice.",
                style = CalloutStyle.WARNING
            )
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun ClassifiedSfpPane() {
    val ext = LedgerTheme.extended
    val currentAssets = 12150f
    val currentLiabilities = 1230f
    val ratio = currentAssets / currentLiabilities
    val clShare = (currentLiabilities / currentAssets).coerceIn(0.05f, 1f)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 720.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = ext.successBg,
                border = BorderStroke(1.dp, ext.successBorder)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Liquidity check",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = String.format("%.2f× covered", ratio),
                            style = TabularNumberBoldStyle,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    LiquidityBarRow("Current assets", "€12,150", 1f, MaterialTheme.colorScheme.secondary)
                    LiquidityBarRow("Current liabilities", "€1,230", clShare, MaterialTheme.colorScheme.error)
                    Text(
                        text = "Current assets (12,150) are much bigger than current liabilities (1,230), so Mina can easily pay her short-term debts.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
        item {
            FinancialStatementCard(
                title = "Statement of Financial Position — Assets",
                subtitle = "Mina's Design Studio · September 30 (reverse liquidity order)",
                lines = MinaFinancialData.classifiedAssets
            )
        }
        item {
            FinancialStatementCard(
                title = "Equity & Liabilities",
                subtitle = "Bank note due in two years → non-current",
                lines = MinaFinancialData.classifiedEquityAndLiabilities
            )
        }
        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun LiquidityBarRow(
    label: String,
    value: String,
    fraction: Float,
    color: androidx.compose.ui.graphics.Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodySmall)
            Text(value, style = TabularNumberBoldStyle)
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp))
                .background(MaterialTheme.colorScheme.surface)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction)
                    .height(10.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(color)
            )
        }
    }
}
