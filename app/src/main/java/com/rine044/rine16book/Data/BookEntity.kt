package com.rine044.rine16book.Data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val author: String,
    val pagesRead: Int = 0,
    val totalPages: Int = 0,
    val status: BookStatus = BookStatus.TO_READ
)

enum class BookStatus {
    TO_READ,
    READING,
    FINISHED
}
