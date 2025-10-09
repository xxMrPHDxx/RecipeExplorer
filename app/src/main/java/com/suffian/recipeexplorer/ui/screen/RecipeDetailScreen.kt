package com.suffian.recipeexplorer.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.suffian.recipeexplorer.model.Recipe

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(recipe: Recipe) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = recipe.name,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                    )
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Recipe Image
                item {
                    AsyncImage(
                        model = recipe.image,
                        contentDescription = null,
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier
                            .fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Metadata (time, servings, difficulty, rating)
                item {
                    Row {
                        Icon(imageVector = Icons.Default.AccessTime, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Prep: ${recipe.prepTimeMinutes} min | Cook: ${recipe.cookTimeMinutes} min")
                    }
                    Row {
                        Text("🍽")
                        // Icon(imageVector = Icons.Filled.Dining, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Servings: ${recipe.servings}")
                    }
                    Row {
                        Text("⭐")
                        // Icon(imageVector = Icons.Filled.Star, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("${recipe.rating} (${recipe.reviewCount} reviews)")
                    }
                    Row {
                        Text("⚡")
                        // Icon(imageVector = Icons.Filled.FlashOn, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Difficulty: ${recipe.difficulty}")
                    }
                    Row {
                        Text("\uD83C\uDF74")
                        // Icon(imageVector = Icons.Filled.Restaurant, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Cuisine: ${recipe.cuisine}")
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Ingredients
                item {
                    Text(
                        "Ingredients",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                items(recipe.ingredients) { ingredient ->
                    Text("• $ingredient", modifier = Modifier.padding(start = 8.dp, top = 4.dp))
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }

                // Instructions
                item {
                    Text(
                        "Instructions",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                items(recipe.instructions.size) { idx ->
                    Text(
                        "${idx + 1}) ${recipe.instructions[idx]}",
                        modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                    )
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }

                // Tags / Meal type
                item {
                    Row {
                        Text(
                            "Tags:",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            recipe.tags.joinToString(),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Light
                        )
                    }
                    Row {
                        Text(
                            "Meal Type:",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            recipe.mealType.joinToString(),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Light
                        )
                    }
                }
            }
        }
    }
}