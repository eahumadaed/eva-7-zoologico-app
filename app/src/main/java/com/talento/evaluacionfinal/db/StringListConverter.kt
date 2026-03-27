package com.talento.evaluacionfinal.db

import androidx.room.TypeConverter

class StringListConverter {
    @TypeConverter
    fun fromList(values: List<String>): String = values.joinToString("||")

    @TypeConverter
    fun toList(value: String): List<String> = value.takeIf { it.isNotBlank() }?.split("||") ?: emptyList()
}
