package com.rapi.notesappai.presentation

import com.rapi.notesappai.data.model.Note
import com.rapi.notesappai.data.repository.NotesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlin.random.Random

class NotesViewModel(
    private val repository: NotesRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()

    init {
        observeNotes()
    }

    private fun observeNotes() {
        viewModelScope.launch {
            repository.getAllNotes().collect { notes ->
                _uiState.update { it.copy(notes = notes) }
            }
        }
    }

    fun onTitleChanged(value: String) {
        _uiState.update { it.copy(titleInput = value, errorMessage = null) }
    }

    fun onContentChanged(value: String) {
        _uiState.update { it.copy(contentInput = value, errorMessage = null) }
    }

    fun setThemeMode(mode: ThemeMode) {
        _uiState.update { it.copy(themeMode = mode) }
    }

    fun setSortOption(option: SortOption) {
        _uiState.update { it.copy(sortOption = option) }
    }

    fun setScreen(screen: Screen) {
        _uiState.update { it.copy(currentScreen = screen) }
    }

    fun addNote() {
        val currentState = _uiState.value
        if (currentState.titleInput.isBlank() || currentState.contentInput.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Judul dan isi catatan tidak boleh kosong.") }
            return
        }

        val newNote = Note(
            id = Random.nextInt().toString(),
            title = currentState.titleInput,
            content = currentState.contentInput,
            date = getCurrentTimestamp()
        )

        viewModelScope.launch {
            repository.saveNote(newNote)
            _uiState.update { state ->
                state.copy(
                    titleInput = "",
                    contentInput = "",
                    errorMessage = null
                )
            }
        }
    }

    private fun getCurrentTimestamp(): String {
        return try {
            // Using kotlin.time.Clock.System.now() which is available in newer Kotlin versions
            kotlin.time.Clock.System.now().toString()
        } catch (e: Exception) {
            "2024-01-01T00:00:00Z"
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }

    fun toggleFavorite(note: Note) {
        viewModelScope.launch {
            repository.updateNote(note.copy(isFavorite = !note.isFavorite))
        }
    }

    fun summarizeNote(note: Note) {
        viewModelScope.launch {
            _uiState.update { state ->
                state.copy(
                    isLoading = true,
                    aiSummary = "",
                    errorMessage = null
                )
            }

            repository.summarizeNote(note)
                .onSuccess { summary ->
                    _uiState.update { state ->
                        state.copy(
                            aiSummary = summary,
                            isLoading = false
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Gagal merangkum catatan."
                        )
                    }
                }
        }
    }

    fun clearSummary() {
        _uiState.update { it.copy(aiSummary = "") }
    }
}
