package com.example.data

object MinaFinancialData {

    val adjustmentsLegend: List<AdjustmentInfo> = listOf(
        AdjustmentInfo("a", "Supplies used", "Dr Supplies Expense 200 / Cr Supplies 200"),
        AdjustmentInfo("b", "Insurance expired", "Dr Insurance Expense 50 / Cr Prepaid Insurance 50"),
        AdjustmentInfo("c", "Depreciation", "Dr Depreciation Expense 100 / Cr Accum. Depr.—Equip. 100"),
        AdjustmentInfo("d", "Advance work done", "Dr Unearned Service Revenue 300 / Cr Service Revenue 300"),
        AdjustmentInfo("e", "Unbilled work", "Dr Accounts Receivable 400 / Cr Service Revenue 400"),
        AdjustmentInfo("f", "Interest owed", "Dr Interest Expense 30 / Cr Interest Payable 30"),
        AdjustmentInfo("g", "Salaries owed", "Dr Salaries and Wages Expense 300 / Cr Salaries and Wages Payable 300")
    )

    val worksheetRows: List<WorksheetRow> = listOf(
        WorksheetRow("Cash", tbDr = "10,100", atbDr = "10,100", fpDr = "10,100"),
        WorksheetRow("Accounts Receivable", tbDr = "800", adjDr = "(e) 400", adjCodes = setOf("e"), atbDr = "1,200", fpDr = "1,200"),
        WorksheetRow("Supplies", tbDr = "500", adjCr = "(a) 200", adjCodes = setOf("a"), atbDr = "300", fpDr = "300"),
        WorksheetRow("Prepaid Insurance", tbDr = "600", adjCr = "(b) 50", adjCodes = setOf("b"), atbDr = "550", fpDr = "550"),
        WorksheetRow("Equipment", tbDr = "4,000", atbDr = "4,000", fpDr = "4,000"),
        WorksheetRow("Notes Payable", tbCr = "3,000", atbCr = "3,000", fpCr = "3,000"),
        WorksheetRow("Accounts Payable", tbCr = "300", atbCr = "300", fpCr = "300"),
        WorksheetRow("Unearned Service Revenue", tbCr = "900", adjDr = "(d) 300", adjCodes = setOf("d"), atbCr = "600", fpCr = "600"),
        WorksheetRow("Share Capital—Ordinary", tbCr = "10,000", atbCr = "10,000", fpCr = "10,000"),
        WorksheetRow("Dividends", tbDr = "600", atbDr = "600", fpDr = "600"),
        WorksheetRow(
            account = "Service Revenue",
            tbCr = "3,500",
            adjCr = "(d) 300\n(e) 400",
            adjCodes = setOf("d", "e"),
            atbCr = "4,200",
            isCr = "4,200"
        ),
        WorksheetRow("Rent Expense", tbDr = "800", atbDr = "800", isDr = "800"),
        WorksheetRow("Advertising Expense", tbDr = "300", atbDr = "300", isDr = "300"),
        WorksheetRow("Supplies Expense", adjDr = "(a) 200", adjCodes = setOf("a"), atbDr = "200", isDr = "200"),
        WorksheetRow("Insurance Expense", adjDr = "(b) 50", adjCodes = setOf("b"), atbDr = "50", isDr = "50"),
        WorksheetRow("Depreciation Expense", adjDr = "(c) 100", adjCodes = setOf("c"), atbDr = "100", isDr = "100"),
        WorksheetRow("Accum. Depreciation—Equip.", adjCr = "(c) 100", adjCodes = setOf("c"), atbCr = "100", fpCr = "100"),
        WorksheetRow("Salaries and Wages Expense", adjDr = "(g) 300", adjCodes = setOf("g"), atbDr = "300", isDr = "300"),
        WorksheetRow("Salaries and Wages Payable", adjCr = "(g) 300", adjCodes = setOf("g"), atbCr = "300", fpCr = "300"),
        WorksheetRow("Interest Expense", adjDr = "(f) 30", adjCodes = setOf("f"), atbDr = "30", isDr = "30"),
        WorksheetRow("Interest Payable", adjCr = "(f) 30", adjCodes = setOf("f"), atbCr = "30", fpCr = "30")
    )

    val worksheetTotals = WorksheetRow(
        account = "Totals",
        tbDr = "17,700", tbCr = "17,700",
        adjDr = "1,380", adjCr = "1,380",
        atbDr = "18,530", atbCr = "18,530",
        isDr = "1,780", isCr = "4,200",
        fpDr = "16,750", fpCr = "14,330"
    )

    val worksheetNetIncome = WorksheetRow(
        account = "Net income",
        isDr = "2,420",
        fpCr = "2,420"
    )

    val worksheetBalancedTotals = WorksheetRow(
        account = "Totals (balanced)",
        isDr = "4,200", isCr = "4,200",
        fpDr = "16,750", fpCr = "16,750"
    )

    val incomeStatementLines: List<StatementLine> = listOf(
        StatementLine("Service revenue", "4,200", isSubtotal = true),
        StatementLine("Expenses", "", isSectionHeader = true),
        StatementLine("Salaries and wages expense", "300", indent = true),
        StatementLine("Supplies expense", "200", indent = true),
        StatementLine("Rent expense", "800", indent = true),
        StatementLine("Insurance expense", "50", indent = true),
        StatementLine("Interest expense", "30", indent = true),
        StatementLine("Depreciation expense", "100", indent = true),
        StatementLine("Advertising expense", "300", indent = true),
        StatementLine("Total expenses", "1,780", isSubtotal = true),
        StatementLine("Net income", "€2,420", isTotal = true)
    )

    val retainedEarningsLines: List<StatementLine> = listOf(
        StatementLine("Retained earnings, September 1", "0"),
        StatementLine("Add: net income", "2,420"),
        StatementLine("Less: dividends", "600"),
        StatementLine("Retained earnings, September 30", "€1,820", isTotal = true)
    )

    val closingEntries: List<ClosingEntry> = listOf(
        ClosingEntry(
            stepNumber = 1,
            letter = "R",
            title = "Revenues → Income Summary",
            explanation = "Debit each revenue account and credit Income Summary.",
            lines = listOf(
                JournalEntryLine("Service Revenue", debit = "4,200"),
                JournalEntryLine("Income Summary", credit = "4,200", isIndented = true)
            )
        ),
        ClosingEntry(
            stepNumber = 2,
            letter = "E",
            title = "Expenses → Income Summary",
            explanation = "Debit Income Summary for the total and credit each expense.",
            lines = listOf(
                JournalEntryLine("Income Summary", debit = "1,780"),
                JournalEntryLine("Rent Expense", credit = "800", isIndented = true),
                JournalEntryLine("Advertising Expense", credit = "300", isIndented = true),
                JournalEntryLine("Supplies Expense", credit = "200", isIndented = true),
                JournalEntryLine("Insurance Expense", credit = "50", isIndented = true),
                JournalEntryLine("Depreciation Expense", credit = "100", isIndented = true),
                JournalEntryLine("Salaries and Wages Expense", credit = "300", isIndented = true),
                JournalEntryLine("Interest Expense", credit = "30", isIndented = true)
            )
        ),
        ClosingEntry(
            stepNumber = 3,
            letter = "I",
            title = "Income Summary → Retained Earnings",
            explanation = "Close net income into Retained Earnings. (With a net loss, reverse Dr and Cr.)",
            lines = listOf(
                JournalEntryLine("Income Summary", debit = "2,420"),
                JournalEntryLine("Retained Earnings", credit = "2,420", isIndented = true)
            )
        ),
        ClosingEntry(
            stepNumber = 4,
            letter = "D",
            title = "Dividends → Retained Earnings",
            explanation = "Dividends go directly to Retained Earnings, never through Income Summary.",
            lines = listOf(
                JournalEntryLine("Retained Earnings", debit = "600"),
                JournalEntryLine("Dividends", credit = "600", isIndented = true)
            )
        )
    )

    val incomeSummaryTAccount = TAccount(
        title = "Income Summary",
        debits = listOf(
            TAccountEntry("(2)", "1,780"),
            TAccountEntry("(3)", "2,420")
        ),
        credits = listOf(
            TAccountEntry("(1)", "4,200")
        ),
        balanceSide = "Dr",
        balanceAmount = "0"
    )

    val retainedEarningsTAccount = TAccount(
        title = "Retained Earnings",
        debits = listOf(
            TAccountEntry("(4)", "600")
        ),
        credits = listOf(
            TAccountEntry("(3)", "2,420")
        ),
        balanceSide = "Cr",
        balanceAmount = "1,820"
    )

    val postClosingTrialBalance: List<TrialBalanceRow> = listOf(
        TrialBalanceRow("Cash", debit = "€10,100"),
        TrialBalanceRow("Accounts Receivable", debit = "1,200"),
        TrialBalanceRow("Supplies", debit = "300"),
        TrialBalanceRow("Prepaid Insurance", debit = "550"),
        TrialBalanceRow("Equipment", debit = "4,000"),
        TrialBalanceRow("Accumulated Depreciation—Equipment", credit = "€100"),
        TrialBalanceRow("Notes Payable", credit = "3,000"),
        TrialBalanceRow("Accounts Payable", credit = "300"),
        TrialBalanceRow("Unearned Service Revenue", credit = "600"),
        TrialBalanceRow("Salaries and Wages Payable", credit = "300"),
        TrialBalanceRow("Interest Payable", credit = "30"),
        TrialBalanceRow("Share Capital—Ordinary", credit = "10,000"),
        TrialBalanceRow("Retained Earnings", credit = "1,820")
    )

    val classifiedAssets: List<StatementLine> = listOf(
        StatementLine("Property, plant, and equipment", "", isSectionHeader = true),
        StatementLine("Equipment", "4,000", indent = true),
        StatementLine("Less: accumulated depreciation", "(100)", indent = true),
        StatementLine("Total property, plant, and equipment", "3,900", isSubtotal = true),
        StatementLine("Current assets", "", isSectionHeader = true),
        StatementLine("Prepaid insurance", "550", indent = true),
        StatementLine("Supplies", "300", indent = true),
        StatementLine("Accounts receivable", "1,200", indent = true),
        StatementLine("Cash", "10,100", indent = true),
        StatementLine("Total current assets", "12,150", isSubtotal = true),
        StatementLine("Total assets", "€16,050", isTotal = true)
    )

    val classifiedEquityAndLiabilities: List<StatementLine> = listOf(
        StatementLine("Equity", "", isSectionHeader = true),
        StatementLine("Share capital—ordinary", "10,000", indent = true),
        StatementLine("Retained earnings", "1,820", indent = true),
        StatementLine("Total equity", "11,820", isSubtotal = true),
        StatementLine("Non-current liabilities", "", isSectionHeader = true),
        StatementLine("Notes payable (due in 2 years)", "3,000", indent = true),
        StatementLine("Current liabilities", "", isSectionHeader = true),
        StatementLine("Accounts payable", "300", indent = true),
        StatementLine("Unearned service revenue", "600", indent = true),
        StatementLine("Salaries and wages payable", "300", indent = true),
        StatementLine("Interest payable", "30", indent = true),
        StatementLine("Total current liabilities", "1,230", isSubtotal = true),
        StatementLine("Total equity and liabilities", "€16,050", isTotal = true)
    )

    val yaziciRows: List<Pair<String, String>> = listOf(
        "Worksheet (TB / Adj / Adjusted)" to "28,700 / 3,440 / 30,190",
        "Income statement (exp / rev)" to "7,740 / 10,600 (Net income 2,860)",
        "Financial position (Dr / Cr)" to "22,450 / 19,590 (+ NI 2,860 Cr)",
        "Closing entries (R, E, I, D)" to "10,600 / 7,740 / 2,860 / 500",
        "Ending retained earnings" to "2,360",
        "Post-closing trial balance" to "21,950 on each side"
    )
}
