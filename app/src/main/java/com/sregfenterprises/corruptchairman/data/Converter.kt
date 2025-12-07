package com.sregfenterprises.corruptchairman.data

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.sregfenterprises.corruptchairman.model.SeasonStats
import java.time.LocalDate

class Converters {

    private val gson = Gson()

    // --- Existing SeasonStats converters --- //
    @TypeConverter
    fun fromSeasonStatsList(value: MutableList<SeasonStats>): String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toSeasonStatsList(value: String): MutableList<SeasonStats> {
        val listType = object : TypeToken<MutableList<SeasonStats>>() {}.type
        return gson.fromJson(value, listType) ?: mutableListOf()
    }

    // --- NEW LocalDate converters --- //
    @TypeConverter
    fun fromLocalDate(date: LocalDate?): String? {
        return date?.toString()
    }

    @TypeConverter
    fun toLocalDate(dateString: String?): LocalDate? {
        return dateString?.let { LocalDate.parse(it) }
    }
}
