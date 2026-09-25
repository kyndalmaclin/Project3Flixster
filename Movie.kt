package com.example.flixster

import com.google.gson.annotations.SerializedName

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    // TMDB returns only a partial path like "/abc123.jpg"
    @SerializedName("poster_path") val posterPath: String?
) {
    val posterUrl: String?
        get() = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" }
}
