package com.example.lab3_mob.model

// Модель данных для фильма/сериала
data class MovieItem(
    val id: Int,
    val title: String,
    val type: ContentType,
    val status: WatchStatus,
    var rating: Int = 0,
    var review: String = ""
)

enum class ContentType {
    MOVIE, SERIES
}

enum class WatchStatus {
    WANT_TO_WATCH, WATCHED
}