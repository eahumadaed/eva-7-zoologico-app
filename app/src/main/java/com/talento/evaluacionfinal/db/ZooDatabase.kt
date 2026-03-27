package com.talento.evaluacionfinal.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [AnimalEntity::class], version = 1, exportSchema = false)
@TypeConverters(StringListConverter::class)
abstract class ZooDatabase : RoomDatabase() {

    abstract fun animalDao(): AnimalDao

    companion object {
        @Volatile
        private var instance: ZooDatabase? = null

        fun getInstance(context: Context): ZooDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    ZooDatabase::class.java,
                    "zoologico_app.db"
                ).build().also { instance = it }
            }
        }
    }
}
