package com.suffian.recipeexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.suffian.recipeexplorer.model.Recipe
import com.suffian.recipeexplorer.ui.screen.RecipeDetailScreen
import com.suffian.recipeexplorer.ui.screen.RecipeListScreen
import com.suffian.recipeexplorer.ui.theme.RecipeExplorerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipeExplorerTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "recipeList") {
                    composable("recipeList") {
                        RecipeListScreen(navController)
                    }
                    composable("recipeDetail") { backStackEntry ->
                        val recipe = navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.get<Recipe>("recipe")
                        if (recipe != null) RecipeDetailScreen(recipe)
                    }
                }
            }
        }
    }
}
