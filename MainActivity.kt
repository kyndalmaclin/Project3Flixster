package com.example.flixster

import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import okhttp3.Headers

private const val TAG = "MainActivity"
private const val API_KEY = "a07e22bc18f5cb106bfe4cc1f83ad8ed"
private const val NOW_PLAYING_URL =
    "https://api.themoviedb.org/3/movie/now_playing?api_key=$API_KEY"

class MainActivity : AppCompatActivity() {

    private val movies = mutableListOf<Movie>()
    private lateinit var adapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvMovies = findViewById<RecyclerView>(R.id.rvMovies)
        adapter = MovieAdapter(movies)
        rvMovies.adapter = adapter

        // Stretch goal: 1 column in portrait, 2 columns in landscape
        val columns =
            if (resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) 2 else 1
        rvMovies.layoutManager = GridLayoutManager(this, columns)

        fetchNowPlaying()
    }

    private fun fetchNowPlaying() {
        val client = AsyncHttpClient()
        client.get(NOW_PLAYING_URL, object : JsonHttpResponseHandler() {

            override fun onSuccess(statusCode: Int, headers: Headers, json: JSON) {
                Log.i(TAG, "onSuccess: $json")
                try {
                    val resultsJson = json.jsonObject.getJSONArray("results").toString()
                    val type = object : TypeToken<List<Movie>>() {}.type
                    val parsed: List<Movie> = Gson().fromJson(resultsJson, type)

                    movies.clear()
                    movies.addAll(parsed)
                    adapter.notifyDataSetChanged()
                } catch (e: Exception) {
                    Log.e(TAG, "Parsing error", e)
                }
            }

            override fun onFailure(
                statusCode: Int,
                headers: Headers?,
                response: String,
                throwable: Throwable?
            ) {
                Log.e(TAG, "onFailure: $statusCode $response", throwable)
            }
        })
    }
}
