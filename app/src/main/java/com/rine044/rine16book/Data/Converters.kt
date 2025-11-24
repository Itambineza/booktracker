package com.rine044.rine16book.Data

import androidx.room.TypeConverter

class Converters {

    @TypeConverter
    fun fromStatus(status: BookStatus): String = status.name

    @TypeConverter
    fun toStatus(value: String): BookStatus =
        BookStatus.valueOf(value)
}
