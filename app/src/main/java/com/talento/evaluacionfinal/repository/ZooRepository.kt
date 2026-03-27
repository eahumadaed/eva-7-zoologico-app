package com.talento.evaluacionfinal.repository

import androidx.lifecycle.LiveData
import com.talento.evaluacionfinal.data.AnimalDetailResponse
import com.talento.evaluacionfinal.data.AnimalSummaryResponse
import com.talento.evaluacionfinal.db.AnimalDao
import com.talento.evaluacionfinal.db.AnimalEntity
import com.talento.evaluacionfinal.network.ZooApiService

class ZooRepository(
    private val apiService: ZooApiService,
    private val animalDao: AnimalDao
) {
    fun observeAnimals(): LiveData<List<AnimalEntity>> = animalDao.observeAnimals()

    fun observeAnimal(animalId: Int): LiveData<AnimalEntity?> = animalDao.observeAnimal(animalId)

    suspend fun refreshAnimals() {
        val remoteAnimals = apiService.getAnimals()
        animalDao.insertSummaries(remoteAnimals.map { it.toSummaryEntity() })
        remoteAnimals.forEach { animal ->
            animalDao.updateSummary(
                id = animal.id,
                nombre = animal.nombre,
                especie = animal.especie,
                habitat = animal.habitat,
                dieta = animal.dieta,
                imagen = animal.imagen
            )
        }
    }

    suspend fun refreshAnimalDetail(animalId: Int) {
        val cached = animalDao.getAnimal(animalId)
        if (cached?.hasFullDetail == true) return
        val detail = apiService.getAnimalDetail(animalId)
        animalDao.insertAnimal(detail.toEntity())
    }

    suspend fun hasLocalAnimals(): Boolean = animalDao.countAnimals() > 0

    private fun AnimalSummaryResponse.toSummaryEntity(): AnimalEntity {
        return AnimalEntity(
            id = id,
            nombre = nombre,
            especie = especie,
            habitat = habitat,
            dieta = dieta,
            imagen = imagen
        )
    }

    private fun AnimalDetailResponse.toEntity(): AnimalEntity {
        return AnimalEntity(
            id = id,
            nombre = nombre,
            especie = especie,
            habitat = habitat,
            dieta = dieta,
            imagen = imagen,
            descripcion = descripcion,
            estadoDeConservacion = estadoDeConservacion,
            esperanzaDeVida = esperanzaDeVida,
            pesoPromedio = pesoPromedio,
            alturaPromedio = alturaPromedio,
            datosCuriosos = datosCuriosos,
            comidasFavoritas = comidasFavoritas,
            predadoresNaturales = predadoresNaturales,
            hasFullDetail = true
        )
    }
}
