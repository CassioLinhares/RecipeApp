package br.com.fiap.recipeapp.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import br.com.fiap.recipeapp.data.local.dao.RecipeDao
import br.com.fiap.recipeapp.data.local.entity.RecipeEntity

@Database(entities = [RecipeEntity::class], version = 1) //dentro dos [passa todas as entidades que serão utilizadas no db]
abstract class AppDatabase : RoomDatabase() {

    abstract fun recipeDao(): RecipeDao //permite o acesso ao db (insert, delete, query).
                //categoriesDao devo fazer a mesma coisa
    companion object { //equivalente ao static do java | não necessita de instanciação para acessar
        private lateinit var instance: AppDatabase

        fun getDatabase(context: Context): AppDatabase {
            if (!::instance.isInitialized) { //singleton
                instance = Room
                    .databaseBuilder(
                        context = context,
                        klass = AppDatabase::class.java,
                        name = "recipes"
                    )
                    .fallbackToDestructiveMigration()
                    .build()
            }
            return instance
        }
    }

}