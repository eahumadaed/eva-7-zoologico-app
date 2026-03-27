package com.talento.evaluacionfinal

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.talento.evaluacionfinal.data.AnimalDetailResponse
import com.talento.evaluacionfinal.data.AnimalSummaryResponse
import com.talento.evaluacionfinal.db.AnimalDao
import com.talento.evaluacionfinal.db.AnimalEntity
import com.talento.evaluacionfinal.network.ZooApiService
import com.talento.evaluacionfinal.repository.ZooRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class ZooRepositoryTest {

    private val fakeDao = FakeAnimalDao()

    @Test
    fun `refreshAnimals stores list from api`() = runTest {
        val repository = ZooRepository(
            apiService = object : ZooApiService {
                override suspend fun getAnimals(): List<AnimalSummaryResponse> {
                    return listOf(
                        AnimalSummaryResponse(
                            id = 1,
                            nombre = "Tigre de Bengala",
                            especie = "Panthera tigris tigris",
                            habitat = "Selva tropical",
                            dieta = "Carnivoro",
                            imagen = "https://example.com/tigre.jpg"
                        )
                    )
                }

                override suspend fun getAnimalDetail(animalId: Int): AnimalDetailResponse {
                    return AnimalDetailResponse(
                        id = animalId,
                        nombre = "Tigre de Bengala",
                        especie = "Panthera tigris tigris",
                        habitat = "Selva tropical",
                        dieta = "Carnivoro",
                        imagen = "https://example.com/tigre.jpg",
                        descripcion = "Descripcion",
                        estadoDeConservacion = "En peligro",
                        esperanzaDeVida = "10-15 anos",
                        pesoPromedio = "220-300 kg",
                        alturaPromedio = "0.9-1.1 m",
                        datosCuriosos = listOf("Dato"),
                        comidasFavoritas = listOf("Ciervo"),
                        predadoresNaturales = listOf("Humanos")
                    )
                }
            },
            animalDao = fakeDao
        )

        repository.refreshAnimals()

        val stored = fakeDao.currentAnimals.first()
        assertEquals("Tigre de Bengala", stored.nombre)
        assertEquals("Selva tropical", stored.habitat)
    }
}

private class FakeAnimalDao : AnimalDao {
    val currentAnimals = mutableListOf<AnimalEntity>()
    private val animalsLiveData = MutableLiveData<List<AnimalEntity>>(emptyList())

    override fun observeAnimals(): LiveData<List<AnimalEntity>> = animalsLiveData

    override fun observeAnimal(animalId: Int): LiveData<AnimalEntity?> = MutableLiveData(currentAnimals.find { it.id == animalId })

    override suspend fun getAnimal(animalId: Int): AnimalEntity? = currentAnimals.find { it.id == animalId }

    override suspend fun countAnimals(): Int = currentAnimals.size

    override suspend fun insertSummaries(animals: List<AnimalEntity>) {
        animals.forEach { animal ->
            if (currentAnimals.none { it.id == animal.id }) {
                currentAnimals.add(animal)
            }
        }
    }

    override suspend fun updateSummary(id: Int, nombre: String, especie: String, habitat: String, dieta: String, imagen: String) {
        val index = currentAnimals.indexOfFirst { it.id == id }
        if (index >= 0) {
            currentAnimals[index] = currentAnimals[index].copy(
                nombre = nombre,
                especie = especie,
                habitat = habitat,
                dieta = dieta,
                imagen = imagen
            )
        }
    }

    override suspend fun insertAnimal(animal: AnimalEntity) {
        val index = currentAnimals.indexOfFirst { it.id == animal.id }
        if (index >= 0) {
            currentAnimals[index] = animal
        } else {
            currentAnimals.add(animal)
        }
    }
}
