package br.com.fiap.recipeapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "TBL_RECIPES")
data class RecipeEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val description: String,
    val url: String
)