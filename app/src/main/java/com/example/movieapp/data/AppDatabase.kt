package com.example.movieapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Define the database and its entities. Version is set to 2.
@Database(entities = [Movie::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // Abstract function to get the MovieDao
    abstract fun movieDao(): MovieDao

    companion object {
        // Volatile instance to ensure visibility across threads
        @Volatile private var INSTANCE: AppDatabase? = null

        // Returns the database instance, creating it if necessary
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "movie_database" // Name of the database
                ).build().also { INSTANCE = it }
            }
        }
    }
}
