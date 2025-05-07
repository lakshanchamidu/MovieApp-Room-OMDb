package com.example.movieapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

// Data Access Object for the Movie entity
@Dao
interface MovieDao {

    // Insert a list of movies into the database, replacing on conflict
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovies(movies: List<Movie>)

    // Retrieve all movies from the database
    @Query("SELECT * FROM movies")
    suspend fun getAllMovies(): List<Movie>

    // Retrieve movies where the actor's name contains the search query (case-insensitive)
    @Query("SELECT * FROM movies WHERE LOWER(actors) LIKE '%' || LOWER(:actorQuery) || '%'")
    suspend fun getMoviesByActor(actorQuery: String): List<Movie>
}