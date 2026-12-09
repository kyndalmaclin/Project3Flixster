package com.example.flixster

import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Read the Movie that MovieAdapter put in the Intent.
        val movie = IntentCompat.getParcelableExtra(intent, EXTRA_MOVIE, Movie::class.java)
        if (movie == null) {
            finish()
            return
        }
        title = movie.title

        findViewById<TextView>(R.id.tvDetailTitle).text = movie.title
        findViewById<TextView>(R.id.tvReleaseDate).text =
            "Released: ${movie.releaseDate.ifBlank { "Unknown" }}"
        findViewById<TextView>(R.id.tvLanguage).text =
            "Language: ${movie.originalLanguage.uppercase().ifBlank { "?" }}"
        findViewById<TextView>(R.id.tvVotes).text =
            String.format("%.1f / 10  (%d votes)", movie.voteAverage, movie.voteCount)
        findViewById<TextView>(R.id.tvDetailOverview).text = movie.overview

        // TMDB scores are out of 10; the RatingBar has 5 stars.
        findViewById<RatingBar>(R.id.ratingBar).rating = (movie.voteAverage / 2).toFloat()

        Glide.with(this)
            .load(movie.backdropUrl ?: movie.posterUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(findViewById<ImageView>(R.id.ivBackdrop))
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    companion object {
        const val EXTRA_MOVIE = "extra_movie"
    }
}
