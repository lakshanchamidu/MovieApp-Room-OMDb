package com.example.movieapp.repository

import com.example.movieapp.data.SimpleMovie
import com.example.movieapp.data.SimpleMovieDto
import com.example.movieapp.network.RetrofitInstance

// Repository class to handle data operations for movies
class MovieRepository {
    private val apiKey = "501d2465" // OMDb API key

    // Searches movies from OMDb API and maps the results to SimpleMovie list
    suspend fun searchMovies(query: String): List<SimpleMovie> {
        val response = RetrofitInstance.api.searchMoviesByTitle(apiKey, query)

        return if (response.isSuccessful) {
            // Map each DTO to a SimpleMovie, handling null fields
            response.body()?.search?.mapNotNull { dto: SimpleMovieDto ->
                dto.title?.let {
                    SimpleMovie(
                        title = it,
                        year = dto.year ?: "",
                        imdbID = dto.imdbID ?: "",
                        poster = dto.poster ?: ""
                    )
                }
            } ?: emptyList() // Return empty list if search is null
        } else {
            emptyList() // Return empty list if response is not successful
        }
    }
}
