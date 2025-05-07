//package com.example.movieapp.screens
//
//import android.content.res.Configuration
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.platform.LocalConfiguration
//import androidx.compose.ui.res.colorResource
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.SpanStyle
//import androidx.compose.ui.text.buildAnnotatedString
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.withStyle
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.lifecycle.viewmodel.compose.viewModel
//import androidx.navigation.NavController
//import com.example.movieapp.R
//import com.example.movieapp.components.GradientButton
//import com.example.movieapp.viewmodel.MovieViewModel
//
//@Composable
//fun HomeScreen(navController: NavController) {
//    val configuration = LocalConfiguration.current
//    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
//    val viewModel: MovieViewModel = viewModel()
//
//    val styledText = buildAnnotatedString {
//        append("Your Ultimate\nMovie ")
//        withStyle(style = SpanStyle(color = colorResource(R.color.orange))) {
//            append("Search")
//        }
//        append("\nHub")
//    }
//
//    Surface(
//        modifier = Modifier.fillMaxSize(),
//        color = Color.Black
//    ) {
//        Box(modifier = Modifier.fillMaxSize()) {
//            Image(
//                painter = painterResource(R.drawable.splashscreenim),
//                contentDescription = null,
//                contentScale = ContentScale.Crop,
//                modifier = Modifier.fillMaxSize()
//            )
//
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(top = 122.dp, start = 25.dp, end = 10.dp),
//                horizontalAlignment = Alignment.Start
//            ) {
//                Text(
//                    text = styledText,
//                    fontSize = 53.sp,
//                    fontWeight = FontWeight.Bold,
//                    color = Color.White
//                )
//                Spacer(modifier = Modifier.height(22.dp))
//            }
//
//            val buttonColumnModifier = if (isLandscape) {
//                Modifier
//                    .align(Alignment.CenterEnd)
//                    .padding(end = 32.dp)
//            } else {
//                Modifier
//                    .align(Alignment.BottomCenter)
//                    .padding(bottom = 32.dp)
//            }
//
//            Column(
//                modifier = buttonColumnModifier,
//                verticalArrangement = Arrangement.spacedBy(12.dp),
//                horizontalAlignment = if (isLandscape) Alignment.End else Alignment.CenterHorizontally
//            ) {
//                GradientButton(
//                    text = "Add Movies to DB",
//                    modifier = if (isLandscape) Modifier.fillMaxWidth(0.35f) else Modifier,
//                    onClick = { viewModel.insertSampleMovies() }
//                )
//                GradientButton(
//                    text = "Search for Movie",
//                    modifier = if (isLandscape) Modifier.fillMaxWidth(0.35f) else Modifier,
//                    onClick = {
//                        navController.navigate("search")
//                    }
//                )
//                GradientButton(
//                    text = "Search for Actors",
//                    modifier = if (isLandscape) Modifier.fillMaxWidth(0.35f) else Modifier,
//                    onClick = {
//                        navController.navigate("actors")
//                    }
//                )
//                GradientButton(
//                    text = "Search Movies Online",
//                    modifier = if (isLandscape) Modifier.fillMaxWidth(0.35f) else Modifier,
//                    onClick = {
//                        navController.navigate("online")
//                    }
//                )
//            }
//        }
//    }
//}

package com.example.movieapp.screens

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.movieapp.R
import com.example.movieapp.components.GradientButton
import com.example.movieapp.viewmodel.MovieViewModel
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(navController: NavController) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val viewModel: MovieViewModel = viewModel()

    val snackbarHostState = remember { SnackbarHostState() }
    val message by viewModel.message.collectAsState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(message) {
        message?.let {
            coroutineScope.launch {
                snackbarHostState.showSnackbar(it)
                viewModel.clearMessage()
            }
        }
    }

    Scaffold(
        containerColor = Color.Black,
        snackbarHost = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                SnackbarHost(hostState = snackbarHostState)
            }
        }
    ) { padding ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(padding)) {

            Image(
                painter = painterResource(R.drawable.splashscreenim),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 52.dp, start = 25.dp, end = 10.dp),
                horizontalAlignment = Alignment.Start
            ) {
                val styledText = buildAnnotatedString {
                    append("Your Ultimate\nMovie ")
                    withStyle(style = SpanStyle(color = colorResource(R.color.orange))) {
                        append("Search")
                    }
                    append("\nHub")
                }

                Text(
                    text = styledText,
                    fontSize = 53.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(22.dp))
            }

            val buttonColumnModifier = if (isLandscape) {
                Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 32.dp)
            } else {
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp)
            }

            Column(
                modifier = buttonColumnModifier,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = if (isLandscape) Alignment.End else Alignment.CenterHorizontally
            ) {
                GradientButton(
                    text = "Add Movies to DB",
                    modifier = if (isLandscape) Modifier.fillMaxWidth(0.35f) else Modifier,
                    onClick = { viewModel.insertSampleMovies() }
                )
                GradientButton(
                    text = "Search for Movie",
                    modifier = if (isLandscape) Modifier.fillMaxWidth(0.35f) else Modifier,
                    onClick = {
                        navController.navigate("search")
                    }
                )
                GradientButton(
                    text = "Search for Actors",
                    modifier = if (isLandscape) Modifier.fillMaxWidth(0.35f) else Modifier,
                    onClick = {
                        navController.navigate("actors")
                    }
                )
                GradientButton(
                    text = "Search Movies Online",
                    modifier = if (isLandscape) Modifier.fillMaxWidth(0.35f) else Modifier,
                    onClick = {
                        navController.navigate("online")
                    }
                )
            }
        }
    }
}

