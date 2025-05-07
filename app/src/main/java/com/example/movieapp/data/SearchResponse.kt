package com.example.movieapp.data

import com.google.gson.annotations.SerializedName

// Data class for the OMDb API search response
data class SearchResponse(
    // Maps the "Search" JSON field to this property
    @SerializedName("Search") val search: List<SimpleMovieDto>?
)
