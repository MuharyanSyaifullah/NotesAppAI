package com.rapi.notesappai

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
