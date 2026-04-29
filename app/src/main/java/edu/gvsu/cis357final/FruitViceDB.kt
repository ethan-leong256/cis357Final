package edu.gvsu.cis357final

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// main Room database
@Database(entities = [StarredFruit::class], version = 1, exportSchema = false)
abstract class FruityViceDatabase : RoomDatabase() {
    abstract fun starredFruitDao(): StarredFruitDao

    companion object {
        // shared instance of DB
        @Volatile
        private var INSTANCE: FruityViceDatabase? = null

        // function ensures only one instance of db is made
        fun getDatabase(context: Context): FruityViceDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext, // use app level context to avoid memory lekas
                    FruityViceDatabase::class.java, // db class Room implements
                    "fruityvice_database" // name of SQLite DB
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
