package ru.student.zd7_v4;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.layout.*;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.navigation.NavHostController;
import androidx.navigation.compose.*;
import com.squareup.picasso.Picasso;
import android.widget.ImageView;
import android.view.LayoutInflater;
import androidx.compose.ui.text.font.FontWeight;
import androidx.room.Room;
import ru.student.zd7_v4.data.*;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a(\u0010\u0004\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007\u001a\u001a\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007\u001a\u0018\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000bH\u0007\u001a\u0010\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0018\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0007\u001a\u0018\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000bH\u0007\u001a\u001c\u0010\u0015\u001a\u00020\u00012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u0017H\u0007\u001a(\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0007\u001a(\u0010\u001b\u001a\u00020\u00012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007\u001a\u0018\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000bH\u0007\u001a\u0010\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u00a8\u0006 "}, d2 = {"AuthorsScreen", "", "dao", "Lru/student/zd7_v4/data/LibraryDao;", "BookDialog", "book", "Lru/student/zd7_v4/data/Book;", "onClose", "Lkotlin/Function0;", "BookImage", "url", "", "modifier", "Landroidx/compose/ui/Modifier;", "BooksScreen", "role", "DirectoryScreen", "LibraryApp", "prefs", "Landroid/content/SharedPreferences;", "LoansScreen", "LoginScreen", "onLogin", "Lkotlin/Function1;", "MainPages", "rootNav", "Landroidx/navigation/NavHostController;", "ReaderDialog", "reader", "Lru/student/zd7_v4/data/Reader;", "ReadersScreen", "SectionsScreen", "app_release"})
public final class MainActivityKt {
    
    @androidx.compose.runtime.Composable
    public static final void LibraryApp(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.LibraryDao dao, @org.jetbrains.annotations.NotNull
    android.content.SharedPreferences prefs) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void LoginScreen(@org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onLogin) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    public static final void MainPages(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.LibraryDao dao, @org.jetbrains.annotations.NotNull
    java.lang.String role, @org.jetbrains.annotations.NotNull
    android.content.SharedPreferences prefs, @org.jetbrains.annotations.NotNull
    androidx.navigation.NavHostController rootNav) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    public static final void BooksScreen(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.LibraryDao dao, @org.jetbrains.annotations.NotNull
    java.lang.String role) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void BookImage(@org.jetbrains.annotations.NotNull
    java.lang.String url, @org.jetbrains.annotations.NotNull
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void BookDialog(@org.jetbrains.annotations.Nullable
    ru.student.zd7_v4.data.Book book, @org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.LibraryDao dao, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onClose) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void DirectoryScreen(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.LibraryDao dao) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void SectionsScreen(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.LibraryDao dao) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void AuthorsScreen(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.LibraryDao dao) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void ReadersScreen(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.LibraryDao dao, @org.jetbrains.annotations.NotNull
    java.lang.String role) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void ReaderDialog(@org.jetbrains.annotations.Nullable
    ru.student.zd7_v4.data.Reader reader, @org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.LibraryDao dao, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onClose) {
    }
    
    @androidx.compose.runtime.Composable
    public static final void LoansScreen(@org.jetbrains.annotations.NotNull
    ru.student.zd7_v4.data.LibraryDao dao, @org.jetbrains.annotations.NotNull
    java.lang.String role) {
    }
}