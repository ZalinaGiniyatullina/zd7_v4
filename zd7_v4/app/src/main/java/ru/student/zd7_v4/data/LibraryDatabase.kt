package ru.student.zd7_v4.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow
import java.util.concurrent.Executors

@Entity(tableName = "sections")
data class Section(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String
)

@Entity(tableName = "authors")
data class Author(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String
)

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val author: String,
    val section: String,
    val isElectronic: Boolean,
    val imageUrl: String = "",
    val description: String = ""
)

@Entity(tableName = "readers")
data class Reader(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String
)

@Entity(tableName = "loans")
data class Loan(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val bookId: Int,
    val readerId: Int,
    val bookTitle: String,
    val readerName: String,
    val issueDate: Long,
    val returnDate: Long,
    val returned: Boolean = false
)

@Dao
interface LibraryDao {
    @Query("SELECT * FROM books ORDER BY id")
    fun getBooks(): Flow<List<Book>>

    @Query("SELECT * FROM sections ORDER BY name")
    fun getSections(): Flow<List<Section>>

    @Query("SELECT * FROM authors ORDER BY name")
    fun getAuthors(): Flow<List<Author>>

    @Query("SELECT * FROM readers ORDER BY name")
    fun getReaders(): Flow<List<Reader>>

    @Query("SELECT * FROM loans ORDER BY id DESC")
    fun getLoans(): Flow<List<Loan>>

    @Insert
    suspend fun addBook(book: Book)

    @Update
    suspend fun updateBook(book: Book)

    @Delete
    suspend fun deleteBook(book: Book)

    @Insert
    suspend fun addReader(reader: Reader)

    @Update
    suspend fun updateReader(reader: Reader)

    @Delete
    suspend fun deleteReader(reader: Reader)

    @Insert
    suspend fun addLoan(loan: Loan)

    @Update
    suspend fun updateLoan(loan: Loan)

    @Insert
    suspend fun addSection(section: Section)

    @Insert
    suspend fun addAuthor(author: Author)

    @Query("SELECT COUNT(*) FROM books")
    suspend fun booksCount(): Int

    @Query("SELECT COUNT(*) FROM readers")
    suspend fun readersCount(): Int
}

@Database(
    entities = [Book::class, Section::class, Author::class, Reader::class, Loan::class],
    version = 1,
    exportSchema = false
)
abstract class LibraryDatabase : RoomDatabase() {
    abstract fun libraryDao(): LibraryDao

    companion object {
        @Volatile
        private var INSTANCE: LibraryDatabase? = null

        fun getDatabase(context: Context): LibraryDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LibraryDatabase::class.java,
                    "library_database"
                ).addCallback(object : RoomDatabase.Callback() {
                    override fun onCreate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                        super.onCreate(db)
                        Executors.newSingleThreadExecutor().execute {
                            INSTANCE?.libraryDao()?.let { dao ->
                                kotlinx.coroutines.runBlocking {
                                    dao.addSection(Section(name = "Художественная литература"))
                                    dao.addSection(Section(name = "Наука"))
                                    dao.addSection(Section(name = "История"))
                                    dao.addSection(Section(name = "Учебная литература"))
                                    dao.addAuthor(Author(name = "Фёдор Достоевский"))
                                    dao.addAuthor(Author(name = "Антон Чехов"))
                                    dao.addAuthor(Author(name = "Александр Пушкин"))
                                    dao.addAuthor(Author(name = "Стивен Хокинг"))
                                    dao.addReader(Reader(name = "Иванов Иван", email = "ivanov@mail.ru"))
                                    dao.addReader(Reader(name = "Петрова Анна", email = "anna@mail.ru"))
                                }
                            }
                        }
                    }
                }).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
