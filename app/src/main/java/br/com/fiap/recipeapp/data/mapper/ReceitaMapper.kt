package br.com.fiap.recipeapp.data.mapper

import br.com.fiap.recipeapp.data.local.entity.RecipeEntity
import br.com.fiap.recipeapp.data.remote.dto.RecipeDto

//nome da fun é toEntity
//extende a classe RecipeDto e retorna uma RecipeEntity
//ou seja, converte um RecipeDto em um RecipeEntity
fun RecipeDto.toEntity() = RecipeEntity(
    id = id,
    title = title,
    description = description,
    url = url
)