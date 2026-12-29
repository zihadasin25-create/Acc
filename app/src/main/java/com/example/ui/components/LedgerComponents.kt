package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.CalloutStyle
import com.example.data.StatementLine
import com.example.data.TAccount
import com.example.ui.theme.LedgerTheme
import com.example.ui.theme.TabularNumberBoldStyle
import com.example.ui.theme.TabularNumberStyle

@Composable
fun CalloutCard(
    title: String? = null,
    body: String,
    style: CalloutStyle = CalloutStyle.INFO,
    modifier: Modifier = Modifier
) {
    val ext = LedgerTheme.extended
    val bgColor = when (style) {
        CalloutStyle.INFO -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.48f)
        CalloutStyle.WARNING -> ext.warningBg
        CalloutStyle.SUCCESS -> ext.successBg
    }
    val borderColor = when (style) {
        CalloutStyle.INFO -> MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
        CalloutStyle.WARNING -> ext.warningBorder
        CalloutStyle.SUCCESS -> ext.successBorder
    }
    val icon = when (style) {
        CalloutStyle.INFO -> Icons.Outlined.Info
        CalloutStyle.WARNING -> Icons.Outlined.WarningAmber
        CalloutStyle.SUCCESS -> Icons.Outlined.Lightbulb
    }
    val iconTint = when (style) {
        CalloutStyle.INFO -> MaterialTheme.colorScheme.primary
        CalloutStyle.WARNING -> ext.warningText
        CalloutStyle.SUCCESS -> MaterialTheme.colorScheme.secondary
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = bgColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                if (!title.isNullOrBlank()) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = iconTint
                    )
                }
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun FlowDiagramStrip(
    steps: List<String>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        steps.forEachIndexed { index, step ->
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Text(
                    text = step,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                )
            }
            if (index < steps.lastIndex) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun FormulaHeroCard(
    title: String,
    lines: List<String>,
    modifier: Modifier = Modifier
) {
    val ext = LedgerTheme.extended
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.primary,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(18.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(ext.brassAccent)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f))
            lines.forEach { line ->
                Text(
                    text = line,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.94f)
                )
            }
        }
    }
}

@Composable
fun SimpleLedgerTable(
    headers: List<String>,
    rows: List<List<String>>,
    footer: String? = null,
    modifier: Modifier = Modifier
) {
    val ext = LedgerTheme.extended
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ext.tableHeaderBg)
                    .padding(horizontal = 10.dp, vertical = 9.dp)
            ) {
                headers.forEachIndexed { idx, header ->
                    val weight = if (headers.size >= 3 && idx == 0 && header.length <= 4) 0.45f else 1f
                    Text(
                        text = header,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = ext.tableHeaderInk,
                        modifier = Modifier
                            .weight(weight)
                            .padding(end = 6.dp)
                    )
                }
            }
            rows.forEachIndexed { rIdx, row ->
                val bg = if (rIdx % 2 == 1) ext.tableAltRow else MaterialTheme.colorScheme.surface
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(bg)
                        .padding(horizontal = 10.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    row.forEachIndexed { cIdx, cell ->
                        val weight = if (headers.size >= 3 && cIdx == 0 && headers[0].length <= 4) 0.45f else 1f
                        Text(
                            text = cell,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = if (cIdx == 0) FontWeight.SemiBold else FontWeight.Normal
                            ),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier
                                .weight(weight)
                                .padding(end = 6.dp)
                        )
                    }
                }
                if (rIdx < rows.lastIndex) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                }
            }
            if (!footer.isNullOrBlank()) {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                Text(
                    text = footer,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}

@Composable
fun FinancialStatementCard(
    title: String,
    subtitle: String,
    lines: List<StatementLine>,
    modifier: Modifier = Modifier
) {
    val ext = LedgerTheme.extended
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        tonalElevation = 1.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ext.tableHeaderBg)
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = ext.tableHeaderInk
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = ext.tableHeaderInk.copy(alpha = 0.8f)
                )
            }
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                lines.forEach { line ->
                    if (line.isSectionHeader) {
                        Text(
                            text = line.label,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(start = 14.dp, end = 14.dp, top = 8.dp, bottom = 3.dp)
                        )
                    } else {
                        if (line.isTotal || line.isSubtotal) {
                            HorizontalDivider(
                                color = if (line.isTotal) ext.ledgerRule else MaterialTheme.colorScheme.outlineVariant,
                                thickness = if (line.isTotal) 1.5.dp else 1.dp,
                                modifier = Modifier.padding(horizontal = 14.dp)
                            )
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    if (line.isTotal) ext.highlightRow.copy(alpha = 0.55f)
                                    else MaterialTheme.colorScheme.surface
                                )
                                .padding(
                                    start = if (line.indent) 26.dp else 14.dp,
                                    end = 14.dp,
                                    top = if (line.isTotal) 8.dp else 5.dp,
                                    bottom = if (line.isTotal) 8.dp else 5.dp
                                ),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = line.label,
                                style = if (line.isTotal || line.isSubtotal) {
                                    MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                } else {
                                    MaterialTheme.typography.bodyMedium
                                },
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 8.dp)
                            )
                            Text(
                                text = line.amount,
                                style = if (line.isTotal || line.isSubtotal) TabularNumberBoldStyle else TabularNumberStyle,
                                color = if (line.isTotal) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.End
                            )
                        }
                        if (line.isTotal) {
                            DoubleUnderline(modifier = Modifier.padding(horizontal = 14.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DoubleUnderline(modifier: Modifier = Modifier) {
    val rule = MaterialTheme.colorScheme.primary
    Column(modifier = modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(rule)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(rule)
        )
    }
}

@Composable
fun TAccountCard(
    tAccount: TAccount,
    modifier: Modifier = Modifier
) {
    val ext = LedgerTheme.extended
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = tAccount.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(6.dp))
            HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.primary)
            Row(modifier = Modifier.fillMaxWidth()) {
                // Debit side
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp, top = 8.dp, bottom = 6.dp)
                ) {
                    Text(
                        text = "Debit",
                        style = MaterialTheme.typography.labelMedium,
                        color = ext.debitInk,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    tAccount.debits.forEach { entry ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = entry.ref,
                                style = TabularNumberStyle,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = entry.amount,
                                style = TabularNumberStyle,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    if (tAccount.balanceSide == "Dr") {
                        Spacer(modifier = Modifier.height(6.dp))
                        HorizontalDivider(color = ext.ledgerRule)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Bal. ${tAccount.balanceAmount}",
                            style = TabularNumberBoldStyle,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.End,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                // Center vertical T-bar
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(92.dp)
                        .background(MaterialTheme.colorScheme.primary)
                )
                // Credit side
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp, top = 8.dp, bottom = 6.dp)
                ) {
                    Text(
                        text = "Credit",
                        style = MaterialTheme.typography.labelMedium,
                        color = ext.creditInk,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    tAccount.credits.forEach { entry ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = entry.ref,
                                style = TabularNumberStyle,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = entry.amount,
                                style = TabularNumberStyle,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    if (tAccount.balanceSide == "Cr") {
                        Spacer(modifier = Modifier.height(6.dp))
                        HorizontalDivider(color = ext.ledgerRule)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Bal. ${tAccount.balanceAmount}",
                            style = TabularNumberBoldStyle,
                            color = MaterialTheme.colorScheme.secondary,
                            textAlign = TextAlign.End,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SectionPillBadge(
    text: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .border(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
            .background(MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}
