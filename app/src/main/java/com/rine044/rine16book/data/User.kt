package com.rine044.rine16book.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val email: String,
    val password: String,      // for assignment, plain text is OK
    val name: String = ""      // to show in Profile tab, etc.
)
