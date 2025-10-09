package com.suffian.recipeexplorer.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavigatorProvider
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeFilterScreen(nav: NavigatorProvider) {
    val difficulty = remember { mutableStateOf<String?>(null) }
    val mealType = remember { mutableStateOf<List<String>?>(null) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Recipe Filter",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                    )
                }
            )
        },
        bottomBar = {
            Button(
                onClick = {

                },
                content = {
                    Text("Apply Filter")
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            Column() {
                DropdownMenu(
                    expanded = false,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    placeholder = { Text("Search recipes...") },
                    trailingIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                skip = 0
                                items.clear()
                                shouldReload = true
                                loadRecipes()
                            }
                        }) {
                            Icon(Icons.Default.Search, contentDescription = "Search")
                        }
                    }
                )
            }
        }
    }
}