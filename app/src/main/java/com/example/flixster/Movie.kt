package com.example.flixster

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Model for one movie from TMDB's top_rated endpoint.
 *
 * @Serializable lets Kotlin Serialization parse the JSON.
 * @Parcelize lets us pass the whole object to DetailActivity inside an Intent.
 */
@Serializable
@Parcelize
data class Movie(
    val id: Int,
    val title: String = "",
    val overview: String = "",
    @SerialName("poster_path") val posterPath: String? = null,
    @SerialName("backdrop_path") val backdropPath: String? = null,
    @SerialName("vote_average") val voteAverage: Double = 0.0,
    @SerialName("vote_count") val voteCount: Int = 0,
    @SerialName("release_date") val releaseDate: String = "",
    @SerialName("original_language") val originalLanguage: String = ""
) : Parcelable {

    // The API only returns partial image paths, so prepend the base URL.
    val posterUrl: String? get() = posterPath?.let { IMAGE_BASE_URL + it }
    val backdropUrl: String? get() = backdropPath?.let { IMAGE_BASE_URL + it }

    companion object {
        const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"
    }
}
