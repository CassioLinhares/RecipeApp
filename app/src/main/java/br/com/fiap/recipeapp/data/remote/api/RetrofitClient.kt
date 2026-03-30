package br.com.fiap.recipeapp.data.remote.api

import br.com.fiap.recipeapp.data.remote.api.RecipeApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RetrofitClient {

    val BASE_URL = "http://10.0.2.2:8080/api/"

    private val retrofitFactory = Retrofit
        .Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun getRecipeApi(): RecipeApi{
        return retrofitFactory.create(RecipeApi::class.java)
    }

}