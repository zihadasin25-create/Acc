package com.example.data

object Chapter4Content {

    val bigIdea = "This chapter finishes the job. You organize the numbers on a worksheet, report them in financial statements, then set revenues, expenses and dividends back to zero so the next period starts clean."

    val sixSentences: List<String> = listOf(
        "A worksheet is an optional table that organizes the end-of-period work.",
        "Financial statements can be prepared straight from it.",
        "Closing entries move revenues, expenses and dividends into Retained Earnings.",
        "A post-closing trial balance checks the accounts that carry on to the next period.",
        "The accounting cycle has nine required steps, and errors are fixed with correcting entries.",
        "A classified statement of financial position puts assets and liabilities into groups."
    )

    val chapterFlow: List<String> = listOf(
        "Adjusted trial balance (Ch. 3)",
        "Financial statements",
        "Closing entries",
        "Post-closing trial balance"
    )

    val parts: List<StudyPart> = listOf(
        StudyPart(
            id = "part_1",
            numberLabel = "Part 1",
            title = "Warm-up from Chapter 3",
            subtitle = "Where Mina's numbers start (adjusted TB = 18,530)",
            sitting = SittingGroup.FIRST_SITTING,
            pdfPages = "p. 1",
            readMinutes = 2,
            blocks = listOf(
                ContentBlock.Paragraph("At the end of Chapter 3, Mina had made her seven adjusting entries (A to G), and her adjusted trial balance showed debits = credits = 18,530. Chapter 4 uses those same numbers."),
                ContentBlock.FlowDiagram(chapterFlow),
                ContentBlock.Heading("The whole chapter in 6 sentences"),
                ContentBlock.BulletList(sixSentences),
                ContentBlock.Callout(
                    title = "Source reference",
                    body = "Based on Weygandt and Kimmel, Financial Accounting with IFRS, 5th edition, Chapter 4 (PDF pages 212–263). Written in simple words.",
                    style = CalloutStyle.INFO
                )
            )
        ),
        StudyPart(
            id = "part_2",
            numberLabel = "Part 2",
            title = "Financial statements in plain words",
            subtitle = "Income statement, retained earnings & financial position",
            sitting = SittingGroup.FIRST_SITTING,
            pdfPages = "p. 2",
            readMinutes = 3,
            blocks = listOf(
                ContentBlock.Paragraph("A financial statement is a short report that answers one question."),
                ContentBlock.SimpleTable(
                    headers = listOf("Statement", "Question it answers", "Contains", "Time"),
                    rows = listOf(
                        listOf("Income statement", "Did we make a profit?", "Revenues and expenses", "For a period"),
                        listOf("Retained earnings statement", "How much profit stayed in the business?", "Old balance, net income, dividends", "For a period"),
                        listOf("Statement of financial position (balance sheet)", "What do we own and owe?", "Assets, liabilities, equity", "On one date")
                    )
                ),
                ContentBlock.Paragraph("Revenues bigger than expenses give net income (profit). Expenses bigger than revenues give a net loss. Another report, the statement of cash flows, comes much later (Chapter 14)."),
                ContentBlock.Heading("How they connect"),
                ContentBlock.FlowDiagram(
                    listOf(
                        "Income statement gives net income 2,420",
                        "Retained earnings statement gives ending balance 1,820",
                        "Statement of financial position uses 1,820"
                    )
                ),
                ContentBlock.Paragraph("Then the statement of financial position shows: assets 16,050 = liabilities 4,230 + equity 11,820. You will see it in full in Part 9."),
                ContentBlock.Callout(
                    title = "New rules note: IFRS 18",
                    body = "IFRS 18 applies to annual periods starting on or after 1 January 2027. It mainly changes the layout of the income statement. Your book uses the older layout, so ask your professor which one the course uses.",
                    style = CalloutStyle.WARNING
                ),
                ContentBlock.ActionShortcut("Open Mina's Statements", ShortcutTarget.STATEMENTS)
            )
        ),
        StudyPart(
            id = "part_3",
            numberLabel = "Part 3",
            title = "The worksheet",
            subtitle = "5 steps & where each account goes in step 4",
            sitting = SittingGroup.FIRST_SITTING,
            pdfPages = "pp. 3–4",
            readMinutes = 4,
            blocks = listOf(
                ContentBlock.Paragraph("A worksheet is a table with many columns, often made in a spreadsheet. It is a working tool: it is not a journal, not part of the ledger, and using it is optional. It helps make fewer mistakes and get the statements out earlier."),
                ContentBlock.SimpleTable(
                    headers = listOf("Step", "What you do", "Columns"),
                    rows = listOf(
                        listOf("1", "Copy the trial balance from the ledger", "Trial Balance"),
                        listOf("2", "Enter the adjustments, each with a letter. Add new accounts below if needed", "Adjustments"),
                        listOf("3", "Combine steps 1 and 2 for each account", "Adjusted Trial Balance"),
                        listOf("4", "Move each amount into one statement column", "Income Statement, or Financial Position"),
                        listOf("5", "Total the columns, find net income or loss, and balance", "The last four columns")
                    )
                ),
                ContentBlock.Heading("Where does each account go in step 4?"),
                ContentBlock.SimpleTable(
                    headers = listOf("Account", "Column"),
                    rows = listOf(
                        listOf("Revenues", "Income statement, Credit"),
                        listOf("Expenses", "Income statement, Debit"),
                        listOf("Assets", "Financial position, Debit"),
                        listOf("Dividends", "Financial position, Debit"),
                        listOf("Liabilities, Share capital, Retained earnings", "Financial position, Credit"),
                        listOf("Accumulated depreciation (contra asset)", "Financial position, Credit")
                    )
                ),
                ContentBlock.Callout(
                    body = "Net income goes in the income statement Debit column and the financial position Credit column. This makes both pairs equal. A net loss goes the opposite way.",
                    style = CalloutStyle.WARNING
                ),
                ContentBlock.ActionShortcut("Explore Mina's Full 10-Column Worksheet", ShortcutTarget.WORKSHEET)
            )
        ),
        StudyPart(
            id = "part_4",
            numberLabel = "Part 4",
            title = "What you do with a finished worksheet",
            subtitle = "From columns to real statements & journal entries",
            sitting = SittingGroup.FIRST_SITTING,
            pdfPages = "p. 5",
            readMinutes = 2,
            blocks = listOf(
                ContentBlock.BulletList(
                    listOf(
                        "Prepare the income statement from the income statement columns.",
                        "Prepare the retained earnings statement and statement of financial position from the financial position columns.",
                        "Then journalize and post the adjusting entries, using the adjustments columns. The worksheet does not replace this: you cannot post from a worksheet."
                    )
                ),
                ContentBlock.Callout(
                    title = "Watch Retained Earnings",
                    body = "The Retained Earnings balance on a worksheet is the old one (for Mina it is zero, so it is not listed). The new balance, 1,820, appears on the statements and reaches the ledger through closing entries.",
                    style = CalloutStyle.INFO
                )
            )
        ),
        StudyPart(
            id = "part_5",
            numberLabel = "Part 5",
            title = "Closing the books (very important!)",
            subtitle = "Temporary vs permanent accounts & R-E-I-D",
            sitting = SittingGroup.SECOND_SITTING,
            pdfPages = "pp. 5–6",
            readMinutes = 4,
            blocks = listOf(
                ContentBlock.Paragraph("At the end of a period, some accounts must start again from zero. If not, next month's profit would be mixed with this month's."),
                ContentBlock.SimpleTable(
                    headers = listOf("Temporary (nominal): closed", "Permanent (real): not closed"),
                    rows = listOf(
                        listOf("All revenues", "All assets"),
                        listOf("All expenses", "All liabilities"),
                        listOf("Dividends", "Equity: Share capital and Retained earnings")
                    )
                ),
                ContentBlock.Paragraph("Income Summary is a helper account used only in closing. It collects revenues and expenses, so Retained Earnings stays tidy."),
                ContentBlock.FormulaCard(
                    title = "Four steps. Memory trick: R – E – I – D",
                    lines = listOf(
                        "1. Revenues → Income Summary (debit each revenue)",
                        "2. Expenses → Income Summary (credit each expense)",
                        "3. Income Summary → Retained Earnings (net income or loss)",
                        "4. Dividends → Retained Earnings"
                    )
                ),
                ContentBlock.BulletList(
                    listOf(
                        "With a net loss, step 3 is reversed: debit Retained Earnings, credit Income Summary.",
                        "Dividends go directly to Retained Earnings, never through Income Summary, because they are not an expense.",
                        "To close an account, enter its balance on the opposite side. Do not double it by mistake.",
                        "In real life, closing is usually done once a year. The book closes monthly to practise."
                    )
                ),
                ContentBlock.ActionShortcut("See Closing Journal Entries & T-Accounts", ShortcutTarget.CLOSING)
            )
        ),
        StudyPart(
            id = "part_6",
            numberLabel = "Part 6",
            title = "The post-closing trial balance",
            subtitle = "Permanent accounts only (€16,150 = €16,150)",
            sitting = SittingGroup.SECOND_SITTING,
            pdfPages = "p. 7",
            readMinutes = 2,
            blocks = listOf(
                ContentBlock.Paragraph("After closing, list the balances again. Only permanent accounts are left, because every temporary account is zero. It checks that debits still equal credits."),
                ContentBlock.Callout(
                    title = "What it cannot catch",
                    body = "Like any trial balance, it cannot catch a transaction that was never recorded, or one recorded twice.",
                    style = CalloutStyle.WARNING
                ),
                ContentBlock.ActionShortcut("View Mina's Post-Closing Trial Balance", ShortcutTarget.POST_CLOSING)
            )
        ),
        StudyPart(
            id = "part_7",
            numberLabel = "Part 7",
            title = "The full accounting cycle",
            subtitle = "All 9 required steps and when each happens",
            sitting = SittingGroup.SECOND_SITTING,
            pdfPages = "p. 8",
            readMinutes = 3,
            blocks = listOf(
                ContentBlock.SimpleTable(
                    headers = listOf("Step", "What", "When"),
                    rows = listOf(
                        listOf("1", "Analyze business transactions", "Daily"),
                        listOf("2", "Journalize the transactions", "Daily"),
                        listOf("3", "Post to the ledger accounts", "Daily"),
                        listOf("4", "Prepare a trial balance", "Monthly, quarterly or yearly"),
                        listOf("5", "Journalize and post adjusting entries", "Monthly, quarterly or yearly"),
                        listOf("6", "Prepare an adjusted trial balance", "Monthly, quarterly or yearly"),
                        listOf("7", "Prepare financial statements", "Monthly, quarterly or yearly"),
                        listOf("8", "Journalize and post closing entries", "Usually once a year"),
                        listOf("9", "Prepare a post-closing trial balance", "Usually once a year")
                    )
                ),
                ContentBlock.Callout(
                    title = "Quick memory check",
                    body = "Optional: a worksheet, and reversing entries (Part 10). Remember: three trial balances (4, 6, 9), and three journalizing steps (2, 5, and 8).",
                    style = CalloutStyle.SUCCESS
                )
            )
        ),
        StudyPart(
            id = "part_8",
            numberLabel = "Part 8",
            title = "Correcting entries",
            subtitle = "Fixing mistakes vs adjusting entries",
            sitting = SittingGroup.SECOND_SITTING,
            pdfPages = "p. 8",
            readMinutes = 3,
            blocks = listOf(
                ContentBlock.Paragraph("When you find a mistake, fix it with a correcting entry as soon as you can. It is not the same as an adjusting entry."),
                ContentBlock.SimpleTable(
                    headers = listOf("", "Adjusting entry", "Correcting entry"),
                    rows = listOf(
                        listOf("Needed?", "Always part of the cycle", "Only if there is an error"),
                        listOf("When?", "At the end of a period", "Whenever you find the error"),
                        listOf("Accounts", "One revenue or expense and one asset or liability", "Any accounts that are wrong")
                    )
                ),
                ContentBlock.Heading("Method: compare the wrong entry with the right one"),
                ContentBlock.SimpleTable(
                    headers = listOf("Case", "Wrong entry made", "Right entry", "Fix"),
                    rows = listOf(
                        listOf("Client pays 400 already billed", "Dr Cash 400\nCr Service Rev 400", "Dr Cash 400\nCr A/R 400", "Dr Service Rev 400\nCr A/R 400"),
                        listOf("Equipment bought on account, 2,500", "Dr Equipment 250\nCr A/P 250", "Dr Equipment 2,500\nCr A/P 2,500", "Dr Equipment 2,250\nCr A/P 2,250")
                    )
                ),
                ContentBlock.Paragraph("(Dr = debit, Cr = credit.) Another method is to reverse the whole wrong entry and then record the right one. Correct errors before closing entries.")
            )
        ),
        StudyPart(
            id = "part_9",
            numberLabel = "Part 9",
            title = "Classified statement of financial position",
            subtitle = "7 groups, reverse liquidity order & operating cycle",
            sitting = SittingGroup.SECOND_SITTING,
            pdfPages = "pp. 9–10",
            readMinutes = 4,
            blocks = listOf(
                ContentBlock.Paragraph("\"Classified\" means similar items are grouped. This helps readers see if the company can pay its debts."),
                ContentBlock.SimpleTable(
                    headers = listOf("Group", "What goes there", "Examples"),
                    rows = listOf(
                        listOf("Intangible assets", "Long-lived, no physical form", "Goodwill, patents, copyrights, trademarks"),
                        listOf("Property, plant, and equipment", "Long-lived, used in the business now", "Land, buildings, equipment (less accum. depr.)"),
                        listOf("Long-term investments", "Held for years, or not used in the business yet", "Shares & bonds held long term, unused land, LT notes rec."),
                        listOf("Current assets", "Cash, or turned into cash or used within one year", "Prepaid items, supplies, inventory, receivables, cash"),
                        listOf("Equity", "Owners' claim", "Share capital, retained earnings"),
                        listOf("Non-current liabilities", "Paid after more than one year", "Mortgage, bonds, long-term notes"),
                        listOf("Current liabilities", "Paid within one year", "Accounts, salaries & interest payable, unearned revenue")
                    )
                ),
                ContentBlock.BulletList(
                    listOf(
                        "\"One year\" becomes the operating cycle if that is longer. This is the average time to buy inventory, sell it and collect the cash.",
                        "The book lists current assets from the slowest to become cash to the fastest, so cash comes last.",
                        "Any part of a long-term debt that is due within the next year is a current liability.",
                        "Liquidity is the ability to pay what is due within a year."
                    )
                ),
                ContentBlock.Callout(
                    title = "Mina's liquidity check",
                    body = "Current assets (12,150) are much bigger than current liabilities (1,230), so Mina can easily pay her short-term debts.",
                    style = CalloutStyle.SUCCESS
                ),
                ContentBlock.ActionShortcut("Inspect Classified SFP & Liquidity Bar", ShortcutTarget.CLASSIFIED)
            )
        ),
        StudyPart(
            id = "part_10",
            numberLabel = "Part 10",
            title = "Appendix 4A: reversing entries (optional)",
            subtitle = "Made on day 1 of next period to ease recording",
            sitting = SittingGroup.APPENDIX,
            pdfPages = "p. 11",
            readMinutes = 2,
            blocks = listOf(
                ContentBlock.Paragraph("A reversing entry is the exact opposite of an adjusting entry, made on the first day of the next period. It is mostly used for accrued revenues and expenses. It only makes later recording easier; the statements do not change."),
                ContentBlock.Heading("Mina owed 300 of salaries on Sep 30 and pays 500 on Oct 2:"),
                ContentBlock.SimpleTable(
                    headers = listOf("Date", "Without reversing (Ch. 3 way)", "With reversing"),
                    rows = listOf(
                        listOf("Oct. 1", "No entry", "Dr Salaries and Wages Payable 300\nCr Salaries and Wages Expense 300"),
                        listOf("Oct. 2", "Dr Salaries & Wages Payable 300\nDr Salaries & Wages Expense 200\nCr Cash 500", "Dr Salaries & Wages Expense 500\nCr Cash 500"),
                        listOf("October expense", "200", "500 − 300 = 200")
                    )
                )
            )
        ),
        StudyPart(
            id = "part_11",
            numberLabel = "Part 11",
            title = "The book's example at a glance",
            subtitle = "Yazici Advertising (amounts in ₺)",
            sitting = SittingGroup.CLASS_REVIEW,
            pdfPages = "p. 11",
            readMinutes = 2,
            blocks = listOf(
                ContentBlock.Paragraph("Your professor may use Yazici Advertising again (amounts in ₺). See PDF pages 214–220 for the worksheet and 222–228 for closing."),
                ContentBlock.SimpleTable(
                    headers = listOf("Item", "Amounts"),
                    rows = MinaFinancialData.yaziciRows.map { listOf(it.first, it.second) }
                )
            )
        ),
        StudyPart(
            id = "part_12",
            numberLabel = "Part 12",
            title = "Traps to watch",
            subtitle = "6 common exam mistakes to avoid",
            sitting = SittingGroup.CLASS_REVIEW,
            pdfPages = "p. 11",
            readMinutes = 2,
            blocks = listOf(
                ContentBlock.BulletList(PracticeContent.trapsToWatch.map { it.explanation }),
                ContentBlock.ActionShortcut("Review Interactive Trap Checklist", ShortcutTarget.TRAPS)
            )
        ),
        StudyPart(
            id = "part_14",
            numberLabel = "Part 14",
            title = "Practise in your book & U.S. GAAP note",
            subtitle = "DO IT! 1–4, MCQs 1–16 & pet service problem",
            sitting = SittingGroup.CLASS_REVIEW,
            pdfPages = "pp. 12 & 15",
            readMinutes = 3,
            blocks = listOf(
                ContentBlock.Paragraph("Your PDF copy has no answers behind the \"Solution\" buttons, so the worked answers are included inside the Book Key tab."),
                ContentBlock.SimpleTable(
                    headers = listOf("Exercise", "PDF page", "What it trains"),
                    rows = listOf(
                        listOf("DO IT! 1", "221", "Worksheet columns"),
                        listOf("DO IT! 2", "229", "Closing entries"),
                        listOf("DO IT! 3", "232", "Correcting entries"),
                        listOf("DO IT! 4", "238", "Classifying accounts"),
                        listOf("Multiple-choice questions", "240–242", "The whole chapter (16 is appendix)"),
                        listOf("Practice Problem (pet service)", "243–244", "Worksheet, statement, closing. It has a net loss")
                    )
                ),
                ContentBlock.Callout(
                    title = "A Look at U.S. GAAP",
                    body = "One useful difference: US companies usually list current assets with cash first, and call the statement a balance sheet.",
                    style = CalloutStyle.SUCCESS
                ),
                ContentBlock.ActionShortcut("Open Book Exercise Answer Key", ShortcutTarget.BOOK_KEY)
            )
        )
    )
}
