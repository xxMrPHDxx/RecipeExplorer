package com.suffian.recipeexplorer.ui.screen

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import coil.compose.AsyncImage
import com.suffian.recipeexplorer.controller.Api
import com.suffian.recipeexplorer.model.Recipe
import com.suffian.recipeexplorer.model.RecipeFilter
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeListScreen(nav: NavHostController) {
    val items = remember {
        mutableStateListOf<Recipe>()
    }
    val filteredItems = remember {
        mutableStateListOf<Recipe>()
    }
    var shouldReload by remember { mutableStateOf(true) }
    var isLoading by remember { mutableStateOf(true) }
    var skip by remember { mutableIntStateOf(0) }
    val scope = rememberCoroutineScope()

    var searchQuery by remember { mutableStateOf<String?>(null) }

    val currentBackStackEntry = nav.currentBackStackEntryAsState().value
    val recipeFilterFlow = currentBackStackEntry?.savedStateHandle?.getStateFlow("filter", RecipeFilter())
    val recipeFilter by recipeFilterFlow?.collectAsState() ?: remember { mutableStateOf(RecipeFilter()) }

    suspend fun loadRecipes() {
        if (!shouldReload) return
        Log.d("SEARCH", "Got search $searchQuery")
        try {
            isLoading = true
            val recipeList = Api.getRecipes(q = searchQuery, limit = 10, skip = skip)
            if (recipeList.recipes.isEmpty()) shouldReload = false;
            items.addAll(recipeList.recipes)
            skip += recipeList.recipes.size;
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            isLoading = false
        }
    }

    LaunchedEffect(Unit) {
        loadRecipes()
    }

    LaunchedEffect(items.size, recipeFilter) {
        fun filterCb(recipe: Recipe): Boolean {
            var flag = true;
            if (recipeFilter.difficulty != null && recipeFilter.difficulty != recipe.difficulty) {
                flag = false;
            }
            if (recipeFilter.mealType != null && recipe.mealType.intersect((recipeFilter.mealType as Iterable<Any?>).asIterable())
                    .isEmpty()
            ) {
                flag = false;
            }
            return flag
        }
        filteredItems.clear()
        if (recipeFilter.difficulty != null && recipeFilter.mealType != null) {
            filteredItems.addAll(items.filter { recipe -> filterCb(recipe) })
        } else {
            filteredItems.addAll(items)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Recipe List",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                    )
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            Column() {
                TextField(
                    value = searchQuery ?: "",
                    onValueChange = {
                        searchQuery = it
                    },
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

                RecipeListView(
                    nav = nav,
                    recipes = filteredItems,
                    loadMore = {
                        if (shouldReload && !isLoading) {
                            scope.launch {
                                loadRecipes()
                            }
                        }
                    },
                    isLoading = isLoading,
                )
            }
        }
    }
}

@Composable
fun RecipeListView(nav: NavHostController, recipes: List<Recipe>, loadMore: () -> Unit, isLoading: Boolean) {
    val gridState = rememberLazyGridState()

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        state = gridState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(recipes) { item ->
            Column(
                modifier = Modifier
                    .padding(8.dp)
                    .clickable {
                        nav.currentBackStackEntry?.savedStateHandle?.set("recipe", item)
                        nav.navigate("recipeDetail")
                    }
            ) {
                AsyncImage(
                    model = item.image,
                    contentDescription = item.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                )
                Text(
                    text = item.name,
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }

        if (isLoading) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator()
                    Text(
                        text = "Loading more...",
                        modifier = Modifier
                            .padding(PaddingValues(start = 16.dp)),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }

    LaunchedEffect(gridState, isLoading) {
        snapshotFlow { gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
            .collect { lastVisible ->
                if (lastVisible != null &&
                    lastVisible >= recipes.lastIndex - 2 && // near the bottom
                    !isLoading
                ) {
                    loadMore()
                }
            }
    }

    LaunchedEffect(recipes.size, isLoading) {
        if (!isLoading && gridState.layoutInfo.totalItemsCount > 0 &&
            gridState.layoutInfo.visibleItemsInfo.size == gridState.layoutInfo.totalItemsCount
        ) {
            loadMore()
        }
    }
}
