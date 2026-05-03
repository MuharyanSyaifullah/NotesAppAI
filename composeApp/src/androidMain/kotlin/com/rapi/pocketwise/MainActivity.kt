package com.rapi.pocketwise

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import com.rapi.pocketwise.data.local.getDatabaseBuilder
import com.rapi.pocketwise.data.local.getRoomDatabase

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
