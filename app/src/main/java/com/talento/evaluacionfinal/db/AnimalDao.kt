package com.talento.evaluacionfinal.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface AnimalDao {
    @Query("SELECT * FROM animals ORDER BY nombre ASC")
    fun observeAnimals(): LiveData<List<AnimalEntity>>

    @Query("SELECT * FROM animals WHERE id = :animalId")
    fun observeAnimal(animalId: Int): LiveData<AnimalEntity?>

    @Query("SELECT * FROM animals WHERE id = :animalId")
    suspend fun getAnimal(animalId: Int): AnimalEntity?

    @Query("SELECT COUNT(id) FROM animals")
    suspend fun countAnimals(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSummaries(animals: List<AnimalEntity>)

    @Query(
        """
        UPDATE animals 
        SET nombre = :nombre, especie = :especie, habitat = :habitat, dieta = :dieta, imagen = :imagen
        WHERE id = :id
        """
    )
    suspend fun updateSummary(
        id: Int,
        nombre: String,
        especie: String,
        habitat: String,
        dieta: String,
        imagen: String
    )

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnimal(animal: AnimalEntity)
}
