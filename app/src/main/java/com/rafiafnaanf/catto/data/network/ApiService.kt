package com.rafiafnaanf.catto.data.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class MeowFact(
    val data: List<String>
)
interface MeowFactsApi {
    @GET("/")
    suspend fun getMeowFact(): MeowFact
}

object RetrofitInstance {
    val meowFactsApi: MeowFactsApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://meowfacts.herokuapp.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MeowFactsApi::class.java)
    }
}
