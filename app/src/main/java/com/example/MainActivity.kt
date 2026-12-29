package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.StudyRepository
import com.example.data.local.StudyDatabase
import com.example.ui.LedgerApp
import com.example.ui.StudyViewModel
import com.example.ui.theme.LedgerCh4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = StudyDatabase.getInstance(applicationContext)
        val repository = StudyRepository(database.studyDao())

        setContent {
            LedgerCh4Theme {
                val studyViewModel: StudyViewModel = viewModel(
                    factory = StudyViewModel.factory(repository)
                )
                LedgerApp(viewModel = studyViewModel)
            }
        }
    }
}
