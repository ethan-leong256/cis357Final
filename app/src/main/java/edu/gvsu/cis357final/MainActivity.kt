package edu.gvsu.cis357final

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.gvsu.cis357final.ui.theme.Cis357finalTheme

//  displays list of all fruits
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cis357finalTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FruityViceApp()
                }
            }
        }
    }
}

// composable used to set up navigation for app
@Composable
fun FruityViceApp() {
    val navController = rememberNavController()
    val viewModel: FruitViewModel = viewModel()
    var selectedFruit by remember { mutableStateOf<Fruit?>(null) }

    NavHost(navController = navController, startDestination = "main") {
        composable("main") {
            MainScreen(
                viewModel = viewModel,
                onFruitClick = { fruit ->
                    selectedFruit = fruit
                    navController.navigate("detail")
                }
            )
        }
        composable("detail") {
            val fruit = selectedFruit
            if (fruit != null) {
                DetailScreen(
                    fruit = fruit,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
