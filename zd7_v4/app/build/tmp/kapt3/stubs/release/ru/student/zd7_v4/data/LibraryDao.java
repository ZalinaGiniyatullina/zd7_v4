package ru.student.zd7_v4.data;

import android.content.Context;
import androidx.room.*;
import kotlinx.coroutines.flow.Flow;
import java.util.concurrent.Executors;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\u0011\u0010\u0017\u001a\u00020\u0018H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u0019\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0012J\u0014\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001e0\u001dH\'J\u0014\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001e0\u001dH\'J\u0014\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001e0\u001dH\'J\u0014\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001e0\u001dH\'J\u0014\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001e0\u001dH\'J\u0011\u0010#\u001a\u00020\u0018H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0019J\u0019\u0010$\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u0019\u0010%\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010&\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\'"}, d2 = {"Lru/student/zd7_v4/data/LibraryDao;", "", "addAuthor", "", "author", "Lru/student/zd7_v4/data/Author;", "(Lru/student/zd7_v4/data/Author;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addBook", "book", "Lru/student/zd7_v4/data/Book;", "(Lru/student/zd7_v4/data/Book;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addLoan", "loan", "Lru/student/zd7_v4/data/Loan;", "(Lru/student/zd7_v4/data/Loan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addReader", "reader", "Lru/student/zd7_v4/data/Reader;", "(Lru/student/zd7_v4/data/Reader;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addSection", "section", "Lru/student/zd7_v4/data/Section;", "(Lru/student/zd7_v4/data/Section;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "booksCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBook", "deleteReader", "getAuthors", "Lkotlinx/coroutines/flow/Flow;", "", "getBooks", "getLoans", "getReaders", "getSections", "readersCount", "updateBook", "updateLoan", "updateReader", "app_release"})
@androidx.room.Dao
public abstract interface LibraryDao {
    
    @androidx.room.Query(value = "SELECT * FROM books ORDER BY id")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<ru.student.zd7_v4.data.Book>> getBooks();
    
    @androidx.room.Query(value = "SELECT * FROM sections ORDER BY name")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<ru.student.zd7_v4.data.Section>> getSections();
    
    @androidx.room.Query(value = "SELECT * FROM authors ORDER BY name")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<ru.student.zd7_v4.data.Author>> getAuthors();
    
    @androidx.room.Query(value = "SELECT * FROM readers ORDER BY name")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<ru.student.zd7_v4.data.Reader>> getReaders();
    
    @androidx.room.Query(value = "SELECT * FROM loans ORDER BY id DESC")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<ru.student.zd7_v4.data.Loan>> getLoans();
    
    @androidx.room.Insert
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object addBook(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.Book book, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object updateBook(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.Book book, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteBook(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.Book book, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object addReader(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.Reader reader, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object updateReader(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.Reader reader, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteReader(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.Reader reader, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object addLoan(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.Loan loan, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object updateLoan(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.Loan loan, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object addSection(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.Section section, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object addAuthor(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.Author author, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM books")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object booksCount(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM readers")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object readersCount(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
}