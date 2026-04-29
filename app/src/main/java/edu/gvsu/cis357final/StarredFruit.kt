package edu.gvsu.cis357final

import androidx.room.Entity
import androidx.room.PrimaryKey


// Room db entity that shows fruit user has starred
@Entity(tableName = "starred_fruits")
data class StarredFruit(
    @PrimaryKey val id: Int,
    val name: String,
    val family: String,
    val genus: String,
    val order: String,
    val calories: Double,
    val carbohydrates: Double,
    val fat: Double,
    val sugar: Double,
    val protein: Double
)
