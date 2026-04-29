package edu.gvsu.cis357final

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

// singleton object handles all HTTP communication
object FruityViceApi {
    private val client = HttpClient(Android) {
        install(ContentNegotiation) { // ContentNegotiation communicates with ktor how to deserialize request and response
            json(Json {
                ignoreUnknownKeys = true // ignore key not in dataclass
                isLenient = true // allow incorrect json values
                coerceInputValues = true // use default value if null field sent
            })
        }
    }

    private const val BASE_URL = "https://www.fruityvice.com/api/fruit"

    //Fetch all fruits from the API.
    suspend fun getAllFruits(): List<Fruit> {
        return client.get("$BASE_URL/all").body()
    }

     // Search fruits by calorie range using the FruityVice range endpoint.
    suspend fun getFruitsByCalorieRange(min: Double, max: Double): List<Fruit> {
        return client.get("$BASE_URL/calories") {
            parameter("min", min)
            parameter("max", max)
        }.body()
    }
}
