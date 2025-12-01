package com.rine044.rine16book.data

import androidx.room.TypeConverter
import java.util.Date

// Kept for future use if you ever add Date fields.
// It's safe even if not currently used by any entity.
class DateConverters {

    @TypeConverter
    fun fromTimestamp(value: Long?): Date? =
        value?.let { Date(it) }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? =
        date?.time
}
