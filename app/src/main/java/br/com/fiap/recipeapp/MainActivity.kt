package br.com.fiap.recipeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import br.com.fiap.recipeapp.data.local.database.AppDatabase
import br.com.fiap.recipeapp.ui.theme.RecipeAppTheme
import kotlin.getValue
import br.com.fiap.recipeapp.data.remote.api.RetrofitClient
import br.com.fiap.recipeapp.data.repository.RecipeRepository
import br.com.fiap.recipeapp.ui.recipe.RecipeScreen
import br.com.fiap.recipeapp.ui.recipe.RecipeViewModel
import br.com.fiap.recipeapp.ui.recipe.RecipeViewModelFactory


class MainActivity : ComponentActivity() {
    private val api by lazy {
        RetrofitClient().getRecipeApi()
    }
    private val dao by lazy {
        AppDatabase.getDatabase(this).recipeDao()
    }
    private val repository by lazy {
        RecipeRepository(api, dao)
    }
    private val viewModel: RecipeViewModel by viewModels {
        RecipeViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipeAppTheme {
                RecipeScreen(viewModel)
            }
        }
    }
}

