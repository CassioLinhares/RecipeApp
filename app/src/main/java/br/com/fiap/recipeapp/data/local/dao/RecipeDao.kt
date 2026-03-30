package br.com.fiap.recipeapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import br.com.fiap.recipeapp.data.local.entity.RecipeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {
    // Listar todas as receitas do banco de dados local
    @Query("SELECT * FROM TBL_RECIPES")
    fun getReceitas(): Flow<List<RecipeEntity>>

    // Cadastrar todas as receitas obtidas na API
    // no banco de dados local
    @Insert(onConflict = OnConflictStrategy.REPLACE) //sobreescreve dados iguais usando como base o id pk
    suspend fun insertAll(recipes: List<RecipeEntity>)

    // Apagar todas as receitas do banco de dados local
    @Query("DELETE FROM TBL_RECIPES")
    suspend fun clear()
}

//interface DAO é uma exigencia do Room para acessar o banco de dados local.