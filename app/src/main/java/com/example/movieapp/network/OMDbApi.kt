package com.example.movieapp.network

import com.example.movieapp.data.SearchResponse


import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

// Interface defining OMDb API endpoints
interface OMDbApi {

    // Searches for movies by title using the "s" query parameter
    @GET(".") // Makes a GET request to the root endpoint
    suspend fun searchMoviesByTitle(
        @Query("apikey") apiKey: String,  // API key for authentication
        @Query("s") query: String         // Search query (movie title)
    ): Response<SearchResponse>          // Returns a response wrapping SearchResponse
}
