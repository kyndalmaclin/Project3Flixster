package com.example.flixster

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import okhttp3.Headers

private const val TAG = "MainActivity"
private const val API_KEY = "a07e22bc18f5cb106bfe4cc1f83ad8ed"
// New API call for Unit 4: top rated movies instead of now playing
private const val TOP_RATED_URL =
    "https://api.themoviedb.org/3/movie/top_rated?api_key=$API_KEY"

class MainActivity : AppCompatActivity() {

    private val movies = mutableListOf<Movie>()
    private lateinit var adapter: MovieAdapter

    // Ignore JSON fields we don't model; turn nulls into defaults.
    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        title = "Top Rated Movies"

        val rvMovies = findViewById<RecyclerView>(R.id.rvMovies)
        adapter = MovieAdapter(movies)
        rvMovies.adapter = adapter
        // New view: a poster grid (2 columns portrait, 3 landscape; see values/integers.xml)
        rvMovies.layoutManager = GridLayoutManager(this, resources.getInteger(R.integer.grid_span))

        fetchMovies()
    }

    private fun fetchMovies() {
        val client = AsyncHttpClient()
        client.get(TOP_RATED_URL, object : JsonHttpResponseHandler() {
            override fun onSuccess(statusCode: Int, headers: Headers, json: JSON) {
                Log.i(TAG, "onSuccess: $json")
                try {
                    val resultsJson = json.jsonObject.getJSONArray("results").toString()
                    val parsed = this@MainActivity.json.decodeFromString<List<Movie>>(resultsJson)
                    movies.addAll(parsed)
                    adapter.notifyDataSetChanged()
                } catch (e: Exception) {
                    Log.e(TAG, "Parse error", e)
                }
            }

            override fun onFailure(
                statusCode: Int, headers: Headers?, response: String?, throwable: Throwable?
            ) {
                Log.e(TAG, "onFailure: $statusCode $response", throwable)
            }
        })
    }
}
