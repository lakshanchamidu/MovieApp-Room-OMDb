package com.example.movieapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Define the Movie entity with the table name "movies"
@Entity(tableName = "movies")
data class Movie(
    // Primary key is the movie title
    @PrimaryKey val title: String,

    // Other movie details stored as columns in the table
    val year: String,
    val rated: String,
    val released: String,
    val runtime: String,
    val genre: String,
    val director: String,
    val writer: String,
    val actors: String,
    val plot: String
)