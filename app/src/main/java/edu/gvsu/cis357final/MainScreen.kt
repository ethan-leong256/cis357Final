package edu.gvsu.cis357final

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val StarredColor = Color(0xFFB2EBF2)
val UnstarredColor = Color(0xFFF9FBE7)
val BorderColor = Color(0xFF80CBC4)
val HeaderColor = Color(0xFF00796B)

@Composable
fun MainScreen(
    viewModel: FruitViewModel,
    onFruitClick: (Fruit) -> Unit
) {
    val fruits by viewModel.displayedFruits.collectAsState()
    val starred by viewModel.starredFruits.collectAsState()
    val error by viewModel.error.collectAsState()
    val minCal by viewModel.minCalorie.collectAsState()
    val maxCal by viewModel.maxCalorie.collectAsState()
    val sortMode by viewModel.sortMode.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF1F8E9))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(HeaderColor)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text("FruityVice", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = minCal,
                onValueChange = { viewModel.setMinCalorie(it) },
                label = { Text("Min Cal") },
                modifier = Modifier.weight(1f),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
            OutlinedTextField(
                value = maxCal,
                onValueChange = { viewModel.setMaxCalorie(it) },
                label = { Text("Max Cal") },
                modifier = Modifier.weight(1f),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )
            Button(
                onClick = { viewModel.search() },
                colors = ButtonDefaults.buttonColors(containerColor = HeaderColor)
            ) {
                Text("Search")
            }
        }

        if (error != null) {
            Text(
                text = error ?: "",
                color = Color.Red,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        else {
            LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth()) {
                items(fruits, key = { it.id }) { fruit ->
                    FruitListItem(
                        fruit = fruit,
                        isStarred = viewModel.isStarred(fruit.id, starred),
                        onClick = { onFruitClick(fruit) }
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFE8F5E9))
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Sort by", modifier = Modifier.padding(end = 8.dp), fontWeight = FontWeight.SemiBold)
            Button(
                onClick = { viewModel.setSortMode(SortMode.BY_NAME) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (sortMode == SortMode.BY_NAME) HeaderColor else Color.LightGray
                ),
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Text("Name")
            }
            Button(
                onClick = { viewModel.setSortMode(SortMode.BY_CALORIE) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (sortMode == SortMode.BY_CALORIE) HeaderColor else Color.LightGray
                )
            ) {
                Text("Calorie")
            }
        }
    }
}

@Composable
fun FruitListItem(fruit: Fruit, isStarred: Boolean, onClick: () -> Unit) {
    val bgColor = if (isStarred) StarredColor else UnstarredColor
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .background(bgColor, shape = MaterialTheme.shapes.small)
            .border(1.5.dp, BorderColor, shape = MaterialTheme.shapes.small)
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(fruit.name, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF004D40))
            Text("Family: ${fruit.family}", fontSize = 13.sp, color = Color(0xFF00695C))
        }
        Text(
            text = "${fruit.nutritions.calories} cal",
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = Color(0xFF37474F)
        )
    }
}
