package com.rapi.notesappai.presentation

import com.rapi.notesappai.data.model.Note

enum class ThemeMode {
    LIGHT, DARK, SYSTEM
}

enum class SortOption {
    NEWEST, OLDEST, TITLE_AZ, TITLE_ZA
}

enum class Screen {
    NOTES, FAVORITES, PROFILE
}

data class NotesUiState(
    val titleInput: String = "",
    val contentInput: String = "",
    val notes: List<Note> = emptyList(),
    val aiSummary: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val sortOption: SortOption = SortOption.NEWEST,
    val currentScreen: Screen = Screen.NOTES
) {
    val sortedNotes: List<Note>
        get() = when (sortOption) {
            SortOption.NEWEST -> notes.sortedByDescending { it.date }
            SortOption.OLDEST -> notes.sortedBy { it.date }
            SortOption.TITLE_AZ -> notes.sortedBy { it.title.lowercase() }
            SortOption.TITLE_ZA -> notes.sortedByDescending { it.title.lowercase() }
        }
}
