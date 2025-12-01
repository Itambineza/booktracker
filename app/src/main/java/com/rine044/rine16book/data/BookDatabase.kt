package com.rine044.rine16book.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Book::class, User::class],
    version = 2,
    exportSchema = false
)
abstract class BookDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: BookDatabase? = null

        fun getInstance(context: Context): BookDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    BookDatabase::class.java,
                    "book_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Insert sample books here
                            populateInitialData(context)
                        }
                    })
                    .build()
                    .also { INSTANCE = it }
            }
        }

        private fun populateInitialData(context: Context) {
            val dao = getInstance(context).bookDao()

            CoroutineScope(Dispatchers.IO).launch {
                dao.insertBook(
                    Book(
                        title = "A Journal for Jordan: A Story of Love and Honor",
                        author = "Dana Canedy",
                        totalPages = 272
                    )
                )

                dao.insertBook(
                    Book(
                        title = "Safe Harbour",
                        author = "Danielle Steel",   // you can change if it's a different author
                        totalPages = 336
                    )
                )

                dao.insertBook(
                    Book(
                        title = "Terms and Conditions (Dreamland Billionaires #2)",
                        author = "Lauren Asher",
                        totalPages = 576
                    )
                )

                dao.insertBook(
                    Book(
                        title = "The Woman Who Loved Jesse James",
                        author = "Jeanne Williams",  // or leave as "Unknown" if you prefer
                        totalPages = 320
                    )
                )

                dao.insertBook(
                    Book(
                        title = "Until the End of Time",
                        author = "Danielle Steel",   // there are multiple books with this title, pick your author
                        totalPages = 336
                    )
                )
            }
        }

    }
}
