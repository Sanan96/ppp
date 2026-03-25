package com.example.movietracker.data

import androidx.room.TypeConverter
import com.example.movietracker.domain.NameAndIdData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converter {

    private val gson = Gson()

    @TypeConverter
    fun fromGenreList(value: List<NameAndIdDataForRoom>): String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toGenreList(value: String): List<NameAndIdDataForRoom> {
        val listType = object : TypeToken<List<NameAndIdDataForRoom>>() {}.type
        return gson.fromJson(value, listType)
    }
}