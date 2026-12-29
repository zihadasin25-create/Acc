package com.example.data

object PracticeContent {

    val selfTestQuestions: List<SelfTestQuestion> = listOf(
        SelfTestQuestion(1, "Is a worksheet a journal, a ledger, or neither?", "Neither. It is an optional working tool.", "Think of it as a spreadsheet helper."),
        SelfTestQuestion(2, "In which two worksheet columns do you enter net income?", "Income statement Debit and financial position Credit.", "Both column pairs need to equal after adding profit."),
        SelfTestQuestion(3, "Which accounts are closed?", "Revenues, expenses, dividends and Income Summary.", "All temporary (nominal) accounts."),
        SelfTestQuestion(4, "List the four closing entries in order.", "Revenues, expenses, Income Summary, dividends (R-E-I-D).", "Use the memory trick R - E - I - D."),
        SelfTestQuestion(5, "Retained earnings starts at 5,000. Revenue 9,000, expenses 6,000, dividends 1,000. Balance after closing?", "7,000.", "5,000 + (9,000 − 6,000) − 1,000."),
        SelfTestQuestion(6, "Which accounts appear on a post-closing trial balance?", "Permanent accounts only.", "Assets, liabilities, Share capital and Retained earnings."),
        SelfTestQuestion(7, "Name the three trial balances in order.", "Trial balance, adjusted trial balance, post-closing trial balance.", "Before adjusting, after adjusting, after closing."),
        SelfTestQuestion(8, "Rent of 700 was recorded as Dr Rent Expense 70, Cr Cash 70. Correcting entry?", "Debit Rent Expense 630; credit Cash 630.", "Compare wrong (70) with right (700). Difference = 630."),
        SelfTestQuestion(9, "A payment of 300 to a supplier was debited to Supplies and credited to Cash. Correcting entry?", "Debit Accounts Payable 300; credit Supplies 300.", "Cash is already right. Swap Supplies out for Accounts Payable."),
        SelfTestQuestion(10, "Classify: a patent; unused land held for the future; a loan due in 5 months.", "Intangible asset; long-term investment; current liability.", "Check physical form, business use, and due date."),
        SelfTestQuestion(11, "Current assets are 8,000 and current liabilities 10,000. What does this suggest?", "Weak liquidity: it may struggle to pay short-term debts.", "Compare CA against CL."),
        SelfTestQuestion(12, "Under the book's IFRS layout, which current asset is usually listed last?", "Cash.", "The book lists slowest-to-cash first, fastest last."),
        SelfTestQuestion(13, "Do reversing entries change the financial statements?", "No.", "They only make next period's routine recording easier.")
    )

    val trapsToWatch: List<TrapItem> = listOf(
        TrapItem(1, "Closing permanent accounts", "Never close assets, liabilities, Share capital or Retained earnings.", "Only close revenues, expenses, Dividends, and Income Summary."),
        TrapItem(2, "Putting Dividends in Income Summary", "Dividends do not go to Income Summary.", "Dividends are not an expense — close them directly to Retained Earnings."),
        TrapItem(3, "Skipping journalizing after a worksheet", "With a worksheet, you must still journalize the adjustments.", "A worksheet is not a journal and cannot be posted directly to the ledger."),
        TrapItem(4, "Misplacing Accumulated Depreciation", "Accumulated depreciation goes to financial position Credit, not to the income statement.", "It is a contra-asset account, not an expense."),
        TrapItem(5, "Unused land in PPE", "Land kept for the future is a long-term investment, not property, plant, and equipment.", "PPE only includes long-lived assets used in the business right now."),
        TrapItem(6, "Ignoring current portion of debt", "A debt due within a year is current, even if it was long-term before.", "Always check the due date from the statement date.")
    )

    val correctingCases: List<CorrectingCase> = listOf(
        CorrectingCase(
            title = "A client pays 400 already billed",
            wrongEntry = "Dr Cash 400\nCr Service Revenue 400",
            rightEntry = "Dr Cash 400\nCr Accounts Receivable 400",
            fixEntry = "Dr Service Revenue 400\nCr Accounts Receivable 400"
        ),
        CorrectingCase(
            title = "Equipment bought on account, 2,500",
            wrongEntry = "Dr Equipment 250\nCr Accounts Payable 250",
            rightEntry = "Dr Equipment 2,500\nCr Accounts Payable 2,500",
            fixEntry = "Dr Equipment 2,250\nCr Accounts Payable 2,250"
        )
    )

    val glossaryTerms: List<GlossaryTerm> = listOf(
        GlossaryTerm("Worksheet", "Optional table for end-of-period work.", "Not a journal or part of the ledger; makes preparing statements easier."),
        GlossaryTerm("Temporary accounts", "Start again from zero each period.", "Revenues, expenses, Dividends, and Income Summary."),
        GlossaryTerm("Permanent accounts", "Balances carry forward.", "Assets, liabilities, Share capital, and Retained earnings."),
        GlossaryTerm("Income Summary", "Helper account used in closing.", "Collects revenues and expenses so Retained Earnings stays tidy."),
        GlossaryTerm("Closing entries", "Move temporary balances to Retained Earnings.", "Always follow R - E - I - D at end of period."),
        GlossaryTerm("Post-closing trial balance", "List of permanent accounts after closing.", "Checks that debits still equal credits going into next period."),
        GlossaryTerm("Correcting entry", "Fixes a mistake.", "Made whenever an error is found, ideally before closing entries."),
        GlossaryTerm("Reversing entry", "Opposite of an adjusting entry, next period.", "Optional Appendix 4A entry made on day 1 of the next period."),
        GlossaryTerm("Current", "Within one year (or operating cycle).", "Applies to both current assets and current liabilities."),
        GlossaryTerm("Liquidity", "Ability to pay short-term debts.", "Mina has CA 12,150 vs CL 1,230 — strong liquidity."),
        GlossaryTerm("Intangible asset", "Valuable, but no physical form.", "Goodwill, patents, copyrights, and trademarks.")
    )

    val bookExercises: List<BookExercise> = listOf(
        BookExercise(
            title = "DO IT! 1",
            pdfPage = "PDF p. 221",
            trains = "Worksheet columns",
            answerSummary = "FP Debit: Cash, Dividends · FP Credit: Accumulated Depreciation, Accounts Payable · IS Credit: Service Revenue · IS Debit: Salaries and Wages Expense."
        ),
        BookExercise(
            title = "DO IT! 2",
            pdfPage = "PDF p. 229",
            trains = "Closing entries",
            answerSummary = "(1) Dr Service Revenue 98,000; Cr Income Summary 98,000.\n(2) Dr Income Summary 80,000; Cr Rent Expense 22,000, Salaries and Wages Expense 51,000, Supplies Expense 7,000.\n(3) Dr Income Summary 18,000; Cr Retained Earnings 18,000.\n(4) Dr Retained Earnings 15,000; Cr Dividends 15,000."
        ),
        BookExercise(
            title = "DO IT! 3 (thousands)",
            pdfPage = "PDF p. 232",
            trains = "Correcting entries",
            answerSummary = "(1) Dr Salaries and Wages Expense 600, Cr Supplies 600.\n(2) Dr Cash 2,800 and Dr Service Revenue 200, Cr Accounts Receivable 3,000.\n(3) Dr Supplies 180, Cr Accounts Payable 180."
        ),
        BookExercise(
            title = "DO IT! 4",
            pdfPage = "PDF p. 238",
            trains = "Classifying accounts",
            answerSummary = "Current liab.: salaries payable, interest payable, unearned revenue. Current assets: short-term debt investments. PPE: equipment, accum. depreciation. Intangible: goodwill. Long-term inv.: long-term share investments. Non-current liab.: mortgage. Equity: share capital. NA: service revenue, depreciation expense."
        ),
        BookExercise(
            title = "Practice Problem (pet service, NT$)",
            pdfPage = "PDF pp. 243–244",
            trains = "Worksheet, statement, closing (net loss)",
            answerSummary = "Adjusted TB: 78,700 · Net loss: 1,400 · Total assets: 70,500 · Total equity: 27,600. To close the loss: Dr Retained Earnings 1,400, Cr Income Summary 1,400."
        )
    )

    val mcqAnswerKey: List<Pair<Int, String>> = listOf(
        1 to "b", 2 to "c", 3 to "c", 4 to "a",
        5 to "b", 6 to "c", 7 to "a", 8 to "d",
        9 to "c", 10 to "d", 11 to "b", 12 to "b",
        13 to "c", 14 to "d", 15 to "a", 16 to "c"
    )

    val lectureTopics: List<LectureTopicTemplate> = listOf(
        LectureTopicTemplate("worksheet", "The worksheet", "My notes, professor's example, what was unclear..."),
        LectureTopicTemplate("statements", "Financial statements", "Layout notes, IFRS 18 mentions, questions..."),
        LectureTopicTemplate("closing", "Closing entries", "R-E-I-D examples, net loss rule notes..."),
        LectureTopicTemplate("post_closing", "Post-closing trial balance and the cycle", "Key steps emphasized in class..."),
        LectureTopicTemplate("correcting", "Correcting entries", "Worked error examples from the board..."),
        LectureTopicTemplate("classified", "Classified statement", "Grouping tricky accounts, liquidity notes..."),
        LectureTopicTemplate("exam_hints", "Exam hints, homework, next topic", "Assigned exercises, due dates, exam clues...")
    )

    val goodQuestions: List<String> = listOf(
        "Will the exam ask for a full worksheet?",
        "Do we need the statement layout from the book or from IFRS 18?",
        "Is the reversing entries appendix included?"
    )

    val drillBank: List<DrillQuestion> = listOf(
        // Temp vs Permanent
        DrillQuestion("tp1", DrillCategory.TEMP_OR_PERM, "Service Revenue", listOf("Temporary (closed)", "Permanent (carried forward)"), 0, "All revenues are temporary accounts and closed to Income Summary."),
        DrillQuestion("tp2", DrillCategory.TEMP_OR_PERM, "Accumulated Depreciation—Equipment", listOf("Temporary (closed)", "Permanent (carried forward)"), 1, "It is a contra-asset account, so it stays open on the post-closing TB."),
        DrillQuestion("tp3", DrillCategory.TEMP_OR_PERM, "Dividends", listOf("Temporary (closed)", "Permanent (carried forward)"), 0, "Dividends are closed directly to Retained Earnings at period end."),
        DrillQuestion("tp4", DrillCategory.TEMP_OR_PERM, "Unearned Service Revenue", listOf("Temporary (closed)", "Permanent (carried forward)"), 1, "Despite having 'revenue' in its name, it is a liability — a permanent account!"),
        DrillQuestion("tp5", DrillCategory.TEMP_OR_PERM, "Retained Earnings", listOf("Temporary (closed)", "Permanent (carried forward)"), 1, "Equity accounts are permanent and receive the closing balances."),
        DrillQuestion("tp6", DrillCategory.TEMP_OR_PERM, "Depreciation Expense", listOf("Temporary (closed)", "Permanent (carried forward)"), 0, "All expenses are temporary and reset to zero each period."),

        // Worksheet Column
        DrillQuestion("wc1", DrillCategory.WORKSHEET_COL, "Where does Accumulated Depreciation go in step 4?", listOf("Income Statement, Dr", "Income Statement, Cr", "Financial Position, Dr", "Financial Position, Cr"), 3, "Contra-assets go to Financial Position Credit."),
        DrillQuestion("wc2", DrillCategory.WORKSHEET_COL, "Where does Dividends go in step 4?", listOf("Income Statement, Dr", "Income Statement, Cr", "Financial Position, Dr", "Financial Position, Cr"), 2, "Dividends reduce equity, never net income, so they go to Financial Position Debit."),
        DrillQuestion("wc3", DrillCategory.WORKSHEET_COL, "Where does Service Revenue go in step 4?", listOf("Income Statement, Dr", "Income Statement, Cr", "Financial Position, Dr", "Financial Position, Cr"), 1, "Revenues always go to Income Statement Credit."),
        DrillQuestion("wc4", DrillCategory.WORKSHEET_COL, "Where is Net Income entered on the worksheet?", listOf("IS Debit & FP Credit", "IS Credit & FP Debit", "IS Debit & FP Debit", "IS Credit & FP Credit"), 0, "Net income balances both column pairs: IS Debit and FP Credit."),
        DrillQuestion("wc5", DrillCategory.WORKSHEET_COL, "Where does Salaries and Wages Expense go?", listOf("Income Statement, Dr", "Income Statement, Cr", "Financial Position, Dr", "Financial Position, Cr"), 0, "Expenses go to Income Statement Debit."),

        // Classified SFP
        DrillQuestion("cf1", DrillCategory.CLASSIFIED_GROUP, "A patent owned by the company", listOf("Intangible assets", "Property, plant & equipment", "Long-term investments", "Current assets"), 0, "Long-lived asset with no physical form."),
        DrillQuestion("cf2", DrillCategory.CLASSIFIED_GROUP, "Unused land held for future expansion", listOf("Intangible assets", "Property, plant & equipment", "Long-term investments", "Current assets"), 2, "Because it is NOT used in the business yet, it is a long-term investment."),
        DrillQuestion("cf3", DrillCategory.CLASSIFIED_GROUP, "A bank loan due in 5 months", listOf("Non-current liabilities", "Current liabilities", "Equity", "Current assets"), 1, "Due within one year means current liability, even if originally long-term."),
        DrillQuestion("cf4", DrillCategory.CLASSIFIED_GROUP, "Goodwill", listOf("Intangible assets", "Property, plant & equipment", "Long-term investments", "Equity"), 0, "Goodwill has value without physical form."),
        DrillQuestion("cf5", DrillCategory.CLASSIFIED_GROUP, "Short-term debt investments", listOf("Long-term investments", "Current assets", "Equity", "Current liabilities"), 1, "Short-term investments convert to cash within a year."),
        DrillQuestion("cf6", DrillCategory.CLASSIFIED_GROUP, "Unearned service revenue", listOf("Current assets", "Non-current liabilities", "Current liabilities", "Equity"), 2, "An obligation to deliver services within one year."),

        // Closing Order (R-E-I-D)
        DrillQuestion("co1", DrillCategory.CLOSING_ORDER, "Which account is closed FIRST?", listOf("Revenues", "Expenses", "Income Summary", "Dividends"), 0, "Remember R - E - I - D: Revenues first."),
        DrillQuestion("co2", DrillCategory.CLOSING_ORDER, "Which account is closed THIRD?", listOf("Revenues", "Expenses", "Income Summary", "Dividends"), 2, "R (1), E (2), I (3 = Income Summary → Retained Earnings), D (4)."),
        DrillQuestion("co3", DrillCategory.CLOSING_ORDER, "How do you close a NET LOSS in step 3?", listOf("Dr Income Summary, Cr Retained Earnings", "Dr Retained Earnings, Cr Income Summary", "Dr Dividends, Cr Income Summary", "Leave Income Summary open"), 1, "A loss reduces Retained Earnings, so Dr Retained Earnings, Cr Income Summary."),
        DrillQuestion("co4", DrillCategory.CLOSING_ORDER, "Dividends are closed directly to:", listOf("Income Summary", "Cash", "Retained Earnings", "Service Revenue"), 2, "Dividends bypass Income Summary because they are not an expense.")
    )
}
