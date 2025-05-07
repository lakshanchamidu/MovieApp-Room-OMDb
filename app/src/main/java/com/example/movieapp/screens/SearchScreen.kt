package com.example.movieapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.movieapp.components.GradientButton
import com.example.movieapp.viewmodel.MovieViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController, viewModel: MovieViewModel = viewModel()) {
    var searchQuery by remember { mutableStateOf("") }
    val isFocused = remember { mutableStateOf(false) }

    val gradientColors = listOf(Color.Black, Color(0xFF1F1C2C))
    val moviesFromDb by viewModel.allMovies
    val searchedMovie by viewModel.searchedMovie

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(colors = gradientColors))
            .padding(horizontal = 20.dp, vertical = 32.dp)
    ) {
        val isLandscape = maxWidth > 600.dp

        val cardGlowBorder = Brush.verticalGradient(
            colors = listOf(Color(0xFFFF00FF), Color(0xFF00FFFF))
        )

        if (isLandscape) {
            Row(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 16.dp)) {
                        IconButton(onClick = {
                            navController.navigate("home") {
                                popUpTo("search") { inclusive = true }
                            }
                        }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Search for Movies", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White, letterSpacing = 2.sp)
                    }

                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        label = { Text("Enter Movie Name", color = Color.White) },
                        textStyle = TextStyle(color = Color.White),
                        modifier = Modifier
                            .fillMaxWidth()
                            .onFocusChanged { isFocused.value = it.isFocused },
                        trailingIcon = {
                            IconButton(onClick = { if (searchQuery.isNotEmpty()) searchQuery = "" }) {
                                Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
                            }
                        },
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedBorderColor = Color.White,
                            unfocusedBorderColor = Color.White,
                            cursorColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    GradientButton(
                        text = "Retrieve Movie",
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { viewModel.searchMovieByTitle(searchQuery) }
                    )
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp)
                ) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            "Movies from Database",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 18.sp,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(bottom = 8.dp)
                    ) {
                        items(moviesFromDb) { movie ->
                            Box(
                                modifier = Modifier
                                    .padding(vertical = 6.dp)
                                    .background(cardGlowBorder, shape = MaterialTheme.shapes.medium)
                                    .padding(2.dp)
                            ) {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = Color.Black)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(movie.title, color = Color.White, fontSize = 20.sp, modifier = Modifier.padding(bottom = 10.dp))
                                        Text("Genre: ${movie.genre}", color = Color.White)
                                        Text("Year: ${movie.year}", color = Color.White)
                                        Text("Plot: ${movie.plot}", color = Color.White, modifier = Modifier.padding(top = 10.dp))
                                    }
                                }
                            }
                        }
                    }
                    searchedMovie?.let { movie ->
                        Box(
                            modifier = Modifier
                                .padding(vertical = 6.dp)
                                .background(cardGlowBorder, shape = MaterialTheme.shapes.medium)
                                .padding(2.dp)
                        ) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = Color.Black)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)
                                    .verticalScroll(rememberScrollState())
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Title: ${movie.title}", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                        IconButton(onClick = { viewModel.clearSearchedMovie() }) {
                                            Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text("Year: ${movie.year}", color = Color.White)
                                    Text("Rated: ${movie.rated}", color = Color.White)
                                    Text("Released: ${movie.released}", color = Color.White)
                                    Text("Runtime: ${movie.runtime}", color = Color.White)
                                    Text("Genre: ${movie.genre}", color = Color.White)
                                    Text("Director: ${movie.director}", color = Color.White)
                                    Text("Writer: ${movie.writer}", color = Color.White)
                                    Text("Actors: ${movie.actors}", color = Color.White)
                                    Text("Plot: ${movie.plot}", color = Color.White, modifier = Modifier.padding(top = 10.dp))

                                    Spacer(modifier = Modifier.height(12.dp))
                                    GradientButton(
                                        text = "Save Movie to DB",
                                        modifier = Modifier.fillMaxWidth(),
                                        onClick = { viewModel.saveSearchedMovieToDB() }
                                    )
                                }
                            }
                        }
                    }

                }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(32.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    IconButton(onClick = {
                        navController.navigate("home") {
                            popUpTo("search") { inclusive = true }
                        }
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Search for Movies", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White, letterSpacing = 2.sp)
                }

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    label = { Text("Enter Movie Name", color = Color.White) },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .onFocusChanged { isFocused.value = it.isFocused },
                    trailingIcon = {
                        IconButton(onClick = {
                            if (searchQuery.isNotEmpty()) searchQuery = ""
                        }) {
                            Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
                        }
                    },
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.White,
                        cursorColor = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                GradientButton(
                    text = "Retrieve Movie",
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { viewModel.searchMovieByTitle(searchQuery) }
                )

                Spacer(modifier = Modifier.height(16.dp))

                searchedMovie?.let { movie ->
                    Box(
                        modifier = Modifier
                            .padding(vertical = 6.dp)
                            .background(cardGlowBorder, shape = MaterialTheme.shapes.medium)
                            .padding(2.dp)
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color.Black)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        "Title: ${movie.title}",
                                        color = Color.White,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    IconButton(onClick = { viewModel.clearSearchedMovie() }) {
                                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))
                                Text("Year: ${movie.year}", color = Color.White)
                                Text("Rated: ${movie.rated}", color = Color.White)
                                Text("Released: ${movie.released}", color = Color.White)
                                Text("Runtime: ${movie.runtime}", color = Color.White)
                                Text("Genre: ${movie.genre}", color = Color.White)
                                Text("Director: ${movie.director}", color = Color.White)
                                Text("Writer: ${movie.writer}", color = Color.White)
                                Text("Actors: ${movie.actors}", color = Color.White)
                                Text(
                                    "Plot: ${movie.plot}",
                                    color = Color.White,
                                    modifier = Modifier.padding(top = 10.dp)
                                )

                                Spacer(modifier = Modifier.height(12.dp))
                                GradientButton(
                                    text = "Save Movie to DB",
                                    modifier = Modifier.fillMaxWidth(),
                                    onClick = { viewModel.saveSearchedMovieToDB() }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text("Movies from Database", color = Color.White, fontWeight = FontWeight.SemiBold)

                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(moviesFromDb) { movie ->
                        Box(
                            modifier = Modifier
                                .padding(vertical = 6.dp)
                                .background(cardGlowBorder, shape = MaterialTheme.shapes.medium)
                                .padding(2.dp)
                        ) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = Color.Black)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(movie.title, color = Color.White, fontSize = 20.sp, modifier = Modifier.padding(bottom = 10.dp))
                                    Text("Genre: ${movie.genre}", color = Color.White)
                                    Text("Year: ${movie.year}", color = Color.White)
                                    Text("Plot: ${movie.plot}", color = Color.White, modifier = Modifier .padding(top = 10.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

