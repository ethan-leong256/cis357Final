package edu.gvsu.cis357final

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


// Detail screen displays  selected fruit details
@Composable
fun DetailScreen(
    fruit: Fruit,
    viewModel: FruitViewModel,
    onBack: () -> Unit
) {
    // collect list of starred fruit from Room db
    // automatically changes
    val starred by viewModel.starredFruits.collectAsState()
    // checks if fruit is stared
    val isStarred = viewModel.isStarred(fruit.id, starred)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0x000000))
    ) {
        Box( // display fruit name
            modifier = Modifier
                .fillMaxWidth()
                .background(HeaderColor)
        ) {
            Text(fruit.name, color = Color.Black, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }

        Column( // Fruit details EX) fruit family
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(fruit.name, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF004D40))
                    Text("Family: ${fruit.family}", fontSize = 14.sp, color = Color(0xFF00695C))
                    Text("Genus: ${fruit.genus}", fontSize = 14.sp, color = Color(0xFF00695C))
                    Text("Order: ${fruit.order}", fontSize = 14.sp, color = Color(0xFF00695C))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card( //Displays nutrient
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Nutritions",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF37474F),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    NutritionRow("Calories", "${fruit.nutritions.calories} cal")
                    NutritionRow("Carbohydrates", "${fruit.nutritions.carbohydrates} gram")
                    NutritionRow("Fat", "${fruit.nutritions.fat} gram")
                    NutritionRow("Sugar", "${fruit.nutritions.sugar} gram")
                    NutritionRow("Protein", "${fruit.nutritions.protein} gram")
                }
            }
        }

        Row( // star/unstar button
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE8F5E9))
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {
                    if (isStarred) viewModel.unstarFruit(fruit.id)
                    else viewModel.starFruit(fruit)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isStarred) Color(0xFFFF7043) else HeaderColor
                )
            ) {
                Text(if (isStarred) "Unstar" else "Star")
            }
            Button( // back button
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF546E7A))
            ) {
                Text("Back")
            }
        }
    }
}

// display nutrient in a horizontal row
@Composable
fun NutritionRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 14.sp, color = Color(0xFF455A64))
        Text(value, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF263238))
    }
}
