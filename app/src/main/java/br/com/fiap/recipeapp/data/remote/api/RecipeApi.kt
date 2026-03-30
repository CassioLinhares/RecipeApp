package br.com.fiap.recipeapp.data.remote.api

import br.com.fiap.recipeapp.data.remote.dto.RecipeDto
import retrofit2.http.GET

interface RecipeApi {
    // Metodo para obter uma lista de receitas da API
    @GET("recipes")
    suspend fun getReceitas(): List<RecipeDto>
}