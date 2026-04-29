package edu.gvsu.cis357final

import androidx.room.*
import kotlinx.coroutines.flow.Flow

// defines all db operations for starred fruit table
@Dao
interface StarredFruitDao {
    @Query("SELECT * FROM starred_fruits")
    fun getAllStarred(): Flow<List<StarredFruit>>

    @Query("SELECT * FROM starred_fruits WHERE id = :fruitId")
    suspend fun getById(fruitId: Int): StarredFruit?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(fruit: StarredFruit)

    @Delete
    suspend fun delete(fruit: StarredFruit)

    @Query("DELETE FROM starred_fruits WHERE id = :fruitId")
    suspend fun deleteById(fruitId: Int)
}
