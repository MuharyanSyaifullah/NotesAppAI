package com.rapi.notesappai.data.repository

import com.rapi.notesappai.data.local.NoteDao
import com.rapi.notesappai.data.model.Note
import com.rapi.notesappai.data.remote.GeminiService
import kotlinx.coroutines.flow.Flow

class NotesRepositoryImpl(
    private val geminiService: GeminiService,
    private val noteDao: NoteDao
) : NotesRepository {

    override fun getAllNotes(): Flow<List<Note>> = noteDao.getAllNotes()

    override suspend fun saveNote(note: Note) {
        noteDao.insertNote(note)
    }

    override suspend fun updateNote(note: Note) {
        noteDao.insertNote(note)
    }

    override suspend fun deleteNote(note: Note) {
        noteDao.deleteNote(note)
    }

    override suspend fun summarizeNote(note: Note): Result<String> {
        if (note.content.isBlank()) {
            return Result.failure(
                Exception("Konten catatan kosong, tidak ada yang bisa diringkas.")
            )
        }

        val prompt = """
            Ringkas catatan berikut dalam 2–3 kalimat, gunakan Bahasa Indonesia yang singkat dan jelas, fokus pada poin utama.

            Judul: ${note.title}
            Isi Catatan:
            ${note.content}
        """.trimIndent()

        val geminiResult = geminiService.generateContent(prompt)

        return geminiResult.fold(
            onSuccess = { summary ->
                Result.success(summary)
            },
            onFailure = { error ->
                val message = error.message.orEmpty()

                val isQuotaOrRateLimitError =
                    message.contains("429") ||
                            message.contains("quota", ignoreCase = true) ||
                            message.contains("rate limit", ignoreCase = true) ||
                            message.contains("RESOURCE_EXHAUSTED", ignoreCase = true) ||
                            message.contains("free tier", ignoreCase = true)

                if (isQuotaOrRateLimitError) {
                    Result.success(
                        generateFallbackSummary(note)
                    )
                } else {
                    Result.failure(error)
                }
            }
        )
    }

    private fun generateFallbackSummary(note: Note): String {
        val firstSentence = note.content.takeWhile { it != '.' && it != '\n' }
        return "Mode Fallback: Gemini API sedang tidak tersedia. Ringkasan singkat: ${firstSentence}..."
    }
}
