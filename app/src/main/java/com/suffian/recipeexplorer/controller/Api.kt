package com.suffian.recipeexplorer.controller

import android.util.Log
import com.suffian.recipeexplorer.model.RecipeList
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

class Api {
    companion object {
        val client = HttpClient(CIO) {
            install(ContentNegotiation) {
                json()
            }
        }

        fun encodeUriComponent(s: String): String {
            return URLEncoder.encode(s, StandardCharsets.UTF_8);
        }

        suspend fun getRecipes(q: String? = null, limit: Int = 10, skip: Int = 0): RecipeList = withContext(Dispatchers.IO) {
            val queryParams = buildMap {
                q?.let { put("q", it) }
                put("limit", limit.toString())
                put("skip", skip.toString())
            }
            val query = queryParams
                .map { (key, value) -> "${encodeUriComponent(key)}=${encodeUriComponent(value)}" }
                .joinToString("&")
            var url = "https://dummyjson.com/recipes/search"
            if (query.isNotEmpty()) url += "?$query"
            Log.d("INFO", "URL: $url")
            val res = client.get(url)
            Log.d("API", "getRecipes: ${res.body<String>()}")
            res.body()
        }
    }
}
