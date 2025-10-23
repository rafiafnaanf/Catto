package com.rafiafnaanf.catto.data

import android.util.Log
import com.rafiafnaanf.catto.data.network.RetrofitInstance

class CatRepository {
    suspend fun getRandomCatImageUrls(count: Int): List<String> {
        return try {
            val cats = mutableListOf<String>()
            repeat(count) {
                val randomParam = System.currentTimeMillis() + it
                cats.add("https://cataas.com/cat?random=$randomParam")
            }
            cats
        } catch (e: Exception) {
            Log.e("CatRepository", "Error fetching cat images", e)
            emptyList()
        }
    }

    suspend fun getMeowFactText(): String {
        return try {
            val factResponse = RetrofitInstance.meowFactsApi.getMeowFact()
            factResponse.data.firstOrNull() ?: "Could not find a cat fact. :("
        } catch (e: Exception) {
            Log.e("CatRepository", "Error fetching meow fact", e)
            "Failed to load a fun fact. Please check your connection."
        }
    }
}
