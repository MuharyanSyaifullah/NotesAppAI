package com.rapi.pocketwise

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import com.rapi.pocketwise.data.local.NoteDatabase
import com.rapi.pocketwise.data.remote.GeminiService
import com.rapi.pocketwise.data.repository.NotesRepositoryImpl
import com.rapi.pocketwise.presentation.NotesScreen
import com.rapi.pocketwise.presentation.NotesViewModel
import com.rapi.pocketwise.presentation.ThemeMode

@Composable
fun App(
    geminiApiKey: String,
    database: NoteDatabase
) {
    val viewModel = remember {
        val geminiService = GeminiService(
            apiKey = geminiApiKey
        )

        val notesRepository = NotesRepositoryImpl(
            geminiService = geminiService,
            noteDao = database.noteDao()
        )

        NotesViewModel(
            repository = notesRepository
        )
    }

    val uiState by viewModel.uiState.collectAsState()
    
    val darkTheme = when (uiState.themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    NotesAppAiTheme(darkTheme = darkTheme) {
        NotesScreen(
            viewModel = viewModel
        )
    }
}

@Composable
fun NotesAppAiTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        darkColorScheme()
    } else {
        lightColorScheme()
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
