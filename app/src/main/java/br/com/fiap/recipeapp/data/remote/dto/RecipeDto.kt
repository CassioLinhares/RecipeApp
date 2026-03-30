package br.com.fiap.recipeapp.data.remote.dto

data class RecipeDto(
    val id: Int,
    val title: String,
    val description: String,
    val url: String
)

//classe de dados que irá representar os dados que desejamos obter da api