package com.rapi.notesappai.data.repository

import com.rapi.notesappai.data.model.Note
import kotlinx.coroutines.flow.Flow

interface NotesRepository {
    fun getAllNotes(): Flow<List<Note>>
    suspend fun saveNote(note: Note)
    suspend fun updateNote(note: Note)
    suspend fun deleteNote(note: Note)
    suspend fun summarizeNote(note: Note): Result<String>
}
