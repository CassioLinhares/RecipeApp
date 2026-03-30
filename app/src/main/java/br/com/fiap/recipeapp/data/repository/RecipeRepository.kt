package br.com.fiap.recipeapp.data.repository

import br.com.fiap.recipeapp.data.local.dao.RecipeDao
import br.com.fiap.recipeapp.data.mapper.toEntity
import br.com.fiap.recipeapp.data.remote.api.RecipeApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RecipeRepository(
    private val api: RecipeApi,
    private val dao: RecipeDao
) {
    val allRecipes = dao.getReceitas()
    suspend fun refreshRecipes() {
        withContext(Dispatchers.IO) { //toda operação de rede e db aconteça em uma thread de segundo plano
            try {
                val remoteRecipes = api.getReceitas()
                dao.insertAll(
                    recipes = remoteRecipes.map { it.toEntity() }
                )
            } catch (e: Exception){
                //falhou internet -> mantém cache
            }
        }
    }
}