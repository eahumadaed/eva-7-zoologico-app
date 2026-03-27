package com.talento.evaluacionfinal.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "animals")
data class AnimalEntity(
    @PrimaryKey val id: Int,
    val nombre: String,
    val especie: String,
    val habitat: String,
    val dieta: String,
    val imagen: String,
    val descripcion: String? = null,
    val estadoDeConservacion: String? = null,
    val esperanzaDeVida: String? = null,
    val pesoPromedio: String? = null,
    val alturaPromedio: String? = null,
    val datosCuriosos: List<String> = emptyList(),
    val comidasFavoritas: List<String> = emptyList(),
    val predadoresNaturales: List<String> = emptyList(),
    val hasFullDetail: Boolean = false
)
