package edu.gvsu.cis357final

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// used to show single fruit retuned from api
@Serializable
data class Fruit(
    val id: Int = 0,
    val name: String = "",
    val family: String = "",
    val genus: String = "",
    val order: String = "",
    val nutritions: Nutritions = Nutritions()
)

// nutrient facts for selected fruit
@Serializable
data class Nutritions(
    val calories: Double = 0.0,
    val carbohydrates: Double = 0.0,
    val fat: Double = 0.0,
    val sugar: Double = 0.0,
    val protein: Double = 0.0
)
