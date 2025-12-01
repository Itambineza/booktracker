package com.rine044.rine16book.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val author: String,
    val totalPages: Int,
    val pagesRead: Int = 0,
    val status: String = "Not started", // "Reading", "Finished"
    val rating: Int? = null,
    val review: String? = null
)
