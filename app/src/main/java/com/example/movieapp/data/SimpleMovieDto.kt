package com.example.movieapp.data

import com.google.gson.annotations.SerializedName

// Data Transfer Object for basic movie info returned by OMDb API
data class SimpleMovieDto(
    @SerializedName("Title") val title: String?,     // Movie title from JSON field "Title"
    @SerializedName("Year") val year: String?,       // Release year from JSON field "Year"
    @SerializedName("imdbID") val imdbID: String?,   // IMDb ID from JSON field "imdbID"
    @SerializedName("Poster") val poster: String?    // Poster URL from JSON field "Poster"
)
