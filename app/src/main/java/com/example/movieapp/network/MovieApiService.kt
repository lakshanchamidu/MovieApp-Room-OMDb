package com.example.movieapp.network

import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object MovieApiService {
    fun fetchMovie(title: String, apiKey: String): JSONObject? {
        val urlString = "https://www.omdbapi.com/?t=${title}&apikey=${apiKey}"
        val url = URL(urlString)

        with(url.openConnection() as HttpURLConnection) {
            requestMethod = "GET"
            inputStream.bufferedReader().use {
                val response = it.readText()
                return JSONObject(response)
            }
        }
    }
}
