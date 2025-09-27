package com.example.flagquiz.ui.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.flagquiz.viewmodel.FlagsViewModel

/**
 * MainScreen is the entry point of the Flag Quiz app.
 * It sets up the NavHost and defines the navigation graph.
 *
 * @param viewModel The [FlagsViewModel] used to manage the game state.
 *                  It is injected using Hilt.
 */
@Composable
fun MainScreen(viewModel: FlagsViewModel = hiltViewModel()) {

        FlagsScreen(viewModel)

}



