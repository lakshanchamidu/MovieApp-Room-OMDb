package com.example.movieapp.viewmodel

import android.app.Application
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.AppDatabase
import com.example.movieapp.data.Movie
import com.example.movieapp.data.SimpleMovie
import com.example.movieapp.data.sampleMovies
import com.example.movieapp.repository.MovieRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

// ViewModel class to manage movie-related data and interact with the repository and database
class MovieViewModel(application: Application) : AndroidViewModel(application) {

    // Message state to show status or error messages
    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    // Repository to fetch online movies
    private val repository = MovieRepository()

    // Online movies state, holds the list of movies fetched from OMDb API
    private val _onlineMovies = MutableStateFlow<List<SimpleMovie>>(emptyList())
    val onlineMovies = _onlineMovies.asStateFlow()

    // Database setup and DAO for local movie storage
    private val db = AppDatabase.getDatabase(application)
    private val dao = db.movieDao()

    // Local movie storage states
    private val _allMovies = mutableStateOf<List<Movie>>(emptyList())
    val allMovies: State<List<Movie>> = _allMovies

    // State for movies filtered by actor search
    private val _actorSearchResults = mutableStateOf<List<Movie>>(emptyList())
    val actorSearchResults: State<List<Movie>> = _actorSearchResults

    // State for the movie searched by title
    private val _searchedMovie = mutableStateOf<Movie?>(null)
    val searchedMovie: State<Movie?> = _searchedMovie

    // OMDb API key for searching online movies
    private val apiKey = "501d2465"

    // Initialize and load movies from the local database
    init {
        loadMovies()
    }

    // Load all movies from the local database
    private fun loadMovies() {
        viewModelScope.launch {
            try {
                _allMovies.value = dao.getAllMovies()
            } catch (e: Exception) {
                Log.e("DBError", "Failed to fetch movies", e)
            }
        }
    }

    // Clear the searched movie state
    fun clearSearchedMovie() {
        _searchedMovie.value = null
    }

    // Search for movies by actor name in the local database
    fun searchMoviesByActor(actorQuery: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val results = dao.getMoviesByActor(actorQuery)
                _actorSearchResults.value = results
            } catch (e: Exception) {
                Log.e("ActorSearch", "Failed to search by actor", e)
                _actorSearchResults.value = emptyList()
            }
        }
    }

    // Insert a list of sample movies into the local database
    fun insertSampleMovies() {
        viewModelScope.launch {
            try {
                dao.insertMovies(sampleMovies)
                loadMovies()
                _message.value = "Movies inserted successfully!"
                Log.d("MovieCheck", "Inserted Movies: ${_allMovies.value}")
            } catch (e: Exception) {
                Log.e("InsertError", "Failed to insert movies", e)
            }
        }
    }

    // Clear the message state
    fun clearMessage() {
        _message.value = null
    }

    // Search for a movie by title from OMDb API
    fun searchMovieByTitle(title: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val urlString = "https://www.omdbapi.com/?t=${title}&apikey=$apiKey"
                val url = URL(urlString)
                val connection = url.openConnection() as HttpURLConnection
                connection.requestMethod = "GET"

                val inputStream = connection.inputStream.bufferedReader().readText()
                val json = JSONObject(inputStream)

                if (json.getString("Response") == "True") {
                    // Map the JSON response to a Movie object
                    val movie = Movie(
                        title = json.getString("Title"),
                        year = json.getString("Year"),
                        rated = json.getString("Rated"),
                        released = json.getString("Released"),
                        runtime = json.getString("Runtime"),
                        genre = json.getString("Genre"),
                        director = json.getString("Director"),
                        writer = json.getString("Writer"),
                        actors = json.getString("Actors"),
                        plot = json.getString("Plot")
                    )
                    _searchedMovie.value = movie
                } else {
                    _searchedMovie.value = null
                    Log.e("MovieSearch", "Movie not found")
                }

            } catch (e: Exception) {
                Log.e("MovieSearch", "Failed to fetch movie", e)
                _searchedMovie.value = null
            }
        }
    }

    // Save the searched movie to the local database
    fun saveSearchedMovieToDB() {
        viewModelScope.launch {
            _searchedMovie.value?.let {
                try {
                    dao.insertMovies(listOf(it))
                    loadMovies()
                } catch (e: Exception) {
                    Log.e("DBSaveError", "Failed to save searched movie", e)
                }
            }
        }
    }

    // Search online movies using the repository
    fun searchOnlineMovies(query: String) {
        viewModelScope.launch {
            val result = repository.searchMovies(query)
            _onlineMovies.value = result
        }
    }
}