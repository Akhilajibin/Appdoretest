package com.example.flagquiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.flagquiz.ui.screen.MainScreen
import com.example.flagquiz.ui.theme.FlagQuizTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * The main activity of the application.
 * This activity is the entry point of the application and sets up the main UI.
 * It uses Jetpack Compose for building the UI and Hilt for dependency injection.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FlagsChallengeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()
                }
            }
        }
    }
}

// ui/theme/Theme.kt
@Composable
fun FlagsChallengeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
      //  colorScheme = LightColorScheme,
       // typography = Typography,
        content = content
    )
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FlagQuizTheme {
        Greeting("Android")
    }
}