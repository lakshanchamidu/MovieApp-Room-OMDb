package com.example.movieapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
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
fun SearchActors(navController: NavController, viewModel: MovieViewModel = viewModel()) {
    var searchQuery by remember { mutableStateOf("") }
    val isFocused = remember { mutableStateOf(false) }
    val gradientColors = listOf(Color.Black, Color(0xFF1F1C2C))
    val movieResults = viewModel.actorSearchResults
    val cardGlowBorder = Brush.verticalGradient(
        colors = listOf(Color(0xFFFF00FF), Color(0xFF00FFFF))
    )
    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == android.content.res.Configuration.ORIENTATION_PORTRAIT

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(colors = gradientColors))
            .padding(horizontal = 20.dp, vertical = if (isPortrait) 32.dp else 16.dp)
    ) {
        if (isPortrait) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                item {
                    Spacer(modifier = Modifier.height(32.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 32.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(onClick = {
                            navController.navigate("home") {
                                popUpTo("actors") { inclusive = true }
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            text = "Search for Actors",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            letterSpacing = 2.sp,
                        )
                    }

                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        label = { Text("Enter Actor Name", color = Color.White) },
                        textStyle = TextStyle(color = Color.White),
                        modifier = Modifier
                            .fillMaxWidth()
                            .onFocusChanged { isFocused.value = it.isFocused },
                        trailingIcon = {
                            IconButton(onClick = {
                                if (searchQuery.isNotEmpty()) searchQuery = ""
                            }) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Clear",
                                    tint = Color.White
                                )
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
                        text = "Search Actors",
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            viewModel.searchMoviesByActor(searchQuery)
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    if (movieResults.value.isNotEmpty()) {
                        movieResults.value.forEach { movie ->
                            Card(
                                modifier = Modifier
                                    .padding(2.dp)
                                    .background(cardGlowBorder, shape = MaterialTheme.shapes.medium)
                                    .padding(vertical = 6.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.Black)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "${movie.title}",
                                        color = Color.White,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )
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
                                }
                            }
                        }
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.Black),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp)
                                    .background(cardGlowBorder, shape = MaterialTheme.shapes.medium)
                                    .padding(2.dp)
                            ) {
                                Text(
                                    text = "No Search Actors",
                                    fontSize = 22.sp,
                                    color = Color.White,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier
                                        .padding(24.dp)
                                        .align(Alignment.CenterHorizontally)
                                )
                            }
                        }
                    }
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 16.dp),
                    verticalArrangement = Arrangement.Top,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(onClick = {
                            navController.navigate("home") {
                                popUpTo("actors") { inclusive = true }
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            text = "Search for Actors",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            letterSpacing = 2.sp,
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        label = { Text("Enter Actor Name", color = Color.White) },
                        textStyle = TextStyle(color = Color.White),
                        modifier = Modifier
                            .fillMaxWidth()
                            .onFocusChanged { isFocused.value = it.isFocused },
                        trailingIcon = {
                            IconButton(onClick = {
                                if (searchQuery.isNotEmpty()) searchQuery = ""
                            }) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Clear",
                                    tint = Color.White
                                )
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
                        text = "Search Actors",
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            viewModel.searchMoviesByActor(searchQuery)
                        }
                    )
                }

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 16.dp),
                    verticalArrangement = Arrangement.Top
                ) {
                    if (movieResults.value.isNotEmpty()) {
                        items(movieResults.value.size) { index ->
                            val movie = movieResults.value[index]
                            Spacer(modifier = Modifier.height(24.dp))

                            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                Text(
                                    "Actors details from Database",
                                    color = Color.White,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            Card(
                                modifier = Modifier
                                    .padding(2.dp)
                                    .background(cardGlowBorder, shape = MaterialTheme.shapes.medium)
                                    .padding(vertical = 6.dp),

                                colors = CardDefaults.cardColors(containerColor = Color.Black)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {

                                    Text(
                                        text = "${movie.title}",
                                        color = Color.White,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )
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
                                }
                            }
                        }
                    } else {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.Black),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp)
                                    .background(cardGlowBorder, shape = MaterialTheme.shapes.medium)
                                    .padding(2.dp)
                            ) {
                                Text(
                                    text = "No Search Actors",
                                    fontSize = 18.sp,
                                    color = Color.White,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier
                                        .padding(24.dp)
                                        .align(Alignment.CenterHorizontally)

                                )
                            }
                        }
                    }
                }
            }
        }
    }
}





