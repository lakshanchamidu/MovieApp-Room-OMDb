package com.example.movieapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


// Singleton object to provide Retrofit instance for OMDb API
object RetrofitInstance {

    // Lazily initialized API interface
    val api: OMDbApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://www.omdbapi.com/") // Base URL for OMDb API
            .addConverterFactory(GsonConverterFactory.create()) // Use Gson for JSON conversion
            .build()
            .create(OMDbApi::class.java) // Create implementation of OMDbApi interface
    }
}
