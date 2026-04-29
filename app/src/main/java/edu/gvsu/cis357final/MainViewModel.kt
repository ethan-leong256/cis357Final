package edu.gvsu.cis357final

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class SortMode { BY_NAME, BY_CALORIE }

class FruitViewModel(application: Application) : AndroidViewModel(application) {

    // DAO used to for all Room db operations on starred fruit
    private val dao = FruityViceDatabase.getDatabase(application).starredFruitDao()

    // full list of fruits from API
    private val _allFruits = MutableStateFlow<List<Fruit>>(emptyList())

    // list of starred fruits from db
    val starredFruits: StateFlow<List<StarredFruit>> = dao.getAllStarred()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // state for minimum calorie search
    private val _minCalorie = MutableStateFlow("")
    // state for max calorie search
    private val _maxCalorie = MutableStateFlow("")
    // read only calorie input
    val minCalorie: StateFlow<String> = _minCalorie
    val maxCalorie: StateFlow<String> = _maxCalorie

    // sort method, by name is default sorting method
    private val _sortMode = MutableStateFlow(SortMode.BY_NAME)
    val sortMode: StateFlow<SortMode> = _sortMode

    // holds most recent error message, displays in app when error happens
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    // sorted list of fruits shown in LazyColumn
    val displayedFruits: StateFlow<List<Fruit>> = combine(
        _allFruits, _sortMode
    ) { fruits, sort ->
        when (sort) {
            SortMode.BY_NAME -> fruits.sortedBy { it.name }
            SortMode.BY_CALORIE -> fruits.sortedBy { it.nutritions.calories }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // fetch all fruits from API
    init {
        loadAllFruits()
    }

    //complete list from API, stores in _allFruits
    private fun loadAllFruits() {
        viewModelScope.launch {
            _error.value = null
            try {
                _allFruits.value = FruityViceApi.getAllFruits()
            } catch (e: Exception) {
                _error.value = "Failed to load fruits: ${e.message}"
            }
        }
    }

    // sets calorie bound for search field
    fun setMinCalorie(value: String) { _minCalorie.value = value }
    fun setMaxCalorie(value: String) { _maxCalorie.value = value }

    // filters based on current calorie range
    fun search() {
        val min = _minCalorie.value.toDoubleOrNull()
        val max = _maxCalorie.value.toDoubleOrNull()
        viewModelScope.launch {
            _error.value = null
            try {
                val all = FruityViceApi.getAllFruits()
                _allFruits.value = if (min == null && max == null) {
                    all // if no range show all fruit
                } else { // defaults if user only inputs one side of range
                    val lo = min ?: 0.0
                    val hi = max ?: Double.MAX_VALUE
                    all.filter { it.nutritions.calories in lo..hi }
                }
            } catch (e: Exception) {
                _error.value = "Search failed: ${e.message}"
            }
        }
    }

    // set sort mode either name or calorie
    fun setSortMode(mode: SortMode) { _sortMode.value = mode }

    fun isStarred(fruitId: Int, starred: List<StarredFruit>) =
        starred.any { it.id == fruitId }

    // saves fruit to Room db, marking as starred
    fun starFruit(fruit: Fruit) {
        viewModelScope.launch {
            dao.insert(
                StarredFruit(
                    id = fruit.id,
                    name = fruit.name,
                    family = fruit.family,
                    genus = fruit.genus,
                    order = fruit.order,
                    calories = fruit.nutritions.calories,
                    carbohydrates = fruit.nutritions.carbohydrates,
                    fat = fruit.nutritions.fat,
                    sugar = fruit.nutritions.sugar,
                    protein = fruit.nutritions.protein
                )
            )
        }
    }

    // remove fruit from star list
    fun unstarFruit(fruitId: Int) {
        viewModelScope.launch { dao.deleteById(fruitId) }
    }
}
