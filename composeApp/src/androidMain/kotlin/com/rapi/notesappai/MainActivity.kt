package com.rapi.notesappai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import com.rapi.notesappai.data.local.getDatabaseBuilder
import com.rapi.notesappai.data.local.getRoomDatabase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val database = remember {
                getRoomDatabase(getDatabaseBuilder(applicationContext))
            }
            App(
                geminiApiKey = BuildConfig.GEMINI_API_KEY,
                database = database
            )
        }
    }
}
