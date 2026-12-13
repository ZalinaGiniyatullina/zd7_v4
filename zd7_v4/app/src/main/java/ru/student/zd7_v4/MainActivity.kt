package ru.student.zd7_v4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.squareup.picasso.Picasso
import android.widget.ImageView
import android.view.LayoutInflater
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.room.Room
import kotlinx.coroutines.launch
import ru.student.zd7_v4.data.*
import java.util.Calendar
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val database = LibraryDatabase.getDatabase(this)
        val prefs = getSharedPreferences("library_login", MODE_PRIVATE)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF3949AB))) {
                LibraryApp(database.libraryDao(), prefs)
            }
        }
    }
}

@Composable
fun LibraryApp(dao: LibraryDao, prefs: android.content.SharedPreferences) {
    var loggedIn by remember { mutableStateOf(prefs.getBoolean("logged", false)) }
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = if (loggedIn) "catalog" else "login") {
        composable("login") {
            LoginScreen { role ->
                prefs.edit().putBoolean("logged", true).putString("role", role).apply()
                loggedIn = true
                navController.navigate("catalog") { popUpTo("login") { inclusive = true } }
            }
        }
        composable("catalog") {
            MainPages(dao, prefs.getString("role", "Студент") ?: "Студент", prefs, navController)
        }
    }
}

@Composable
fun LoginScreen(onLogin: (String) -> Unit) {
    var email by rememberSaveable { mutableStateOf("") }
    var login by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var role by rememberSaveable { mutableStateOf("Студент") }
    var error by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Вход в библиотеку",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        Text("Электронная почта")
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("Введите почту") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true
        )

        Spacer(Modifier.height(10.dp))
        Text("Логин")
        OutlinedTextField(
            value = login,
            onValueChange = { login = it },
            placeholder = { Text("Введите логин") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(10.dp))
        Text("Пароль")
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Введите пароль") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true
        )

        Text("Роль", modifier = Modifier.padding(top = 14.dp))
        Column {
            listOf("Библиотекарь", "Преподаватель", "Студент").forEach { item ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = role == item, onClick = { role = item })
                    Text(item)
                }
            }
        }

        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = {
                val correctEmail = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
                val correct = when (role) {
                    "Библиотекарь" -> login == "librarian" && password == "123456"
                    "Преподаватель" -> login == "teacher" && password == "123456"
                    else -> login == "student" && password == "123456"
                }

                if (!correctEmail) error = "Введите правильную почту"
                else if (password.length < 6) error = "Пароль должен содержать минимум 6 символов"
                else if (!correct) error = "Неверный логин или пароль"
                else {
                    error = ""
                    onLogin(role)
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
        ) {
            Text("Войти")
        }

        Text(
            "Тестовые логины:\nlibrarian / 123456\nteacher / 123456\nstudent / 123456",
            modifier = Modifier.padding(top = 12.dp),
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainPages(dao: LibraryDao, role: String, prefs: android.content.SharedPreferences, rootNav: NavHostController) {
    val navController = rememberNavController()

    //Разделы
    val pages = when (role) {
        "Библиотекарь" -> listOf(
            Pair("catalog", "Книги"),
            Pair("directory", "Справочник"),
            Pair("readers", "Читатели"),
            Pair("loans", "Выдача")
        )
        "Преподаватель" -> listOf(
            Pair("catalog", "Книги"),
            Pair("directory", "Справочник")
        )
        else -> listOf(
            Pair("catalog", "Книги"),
            Pair("directory", "Справочник")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(role) },
                actions = {
                    TextButton(onClick = {
                        prefs.edit().clear().apply()
                        rootNav.navigate("login") { popUpTo(0) }
                    }) {
                        Text("Выйти")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                pages.forEach { page ->
                    NavigationBarItem(
                        selected = navController.currentBackStackEntryAsState().value?.destination?.route == page.first,
                        onClick = {
                            navController.navigate(page.first) {
                                launchSingleTop = true
                                popUpTo("catalog") { saveState = true }
                                restoreState = true
                            }
                        },
                        icon = {},
                        label = { Text(page.second) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "catalog",
            modifier = Modifier.padding(padding)
        ) {
            composable("catalog") { BooksScreen(dao, role) }
            composable("directory") { DirectoryScreen(dao) }
            composable("readers") { ReadersScreen(dao, role) }
            composable("loans") { LoansScreen(dao, role) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BooksScreen(dao: LibraryDao, role: String) {
    val books by dao.getBooks().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var search by rememberSaveable { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    var editBook by remember { mutableStateOf<Book?>(null) }
    var apiResults by remember { mutableStateOf(emptyList<GoogleBook>()) }
    var apiMessage by remember { mutableStateOf("") }
    val canEdit = role == "Библиотекарь"

    Column(Modifier.fillMaxSize().padding(12.dp)) {
        AndroidView(factory = { context ->
            LayoutInflater.from(context).inflate(R.layout.carousel_view, null)
        }, modifier = Modifier.fillMaxWidth().height(58.dp))
        OutlinedTextField(search, { search = it }, label = { Text("Поиск по названию книги") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (canEdit) Button(onClick = { editBook = null; showDialog = true }, modifier = Modifier.weight(1f)) { Text("Добавить книгу") }
            Button(onClick = {
                scope.launch {
                    apiMessage = "Ищем в Google Books..."
                    apiResults = GoogleBooksApi.searchBooks(search.ifBlank { "книги" })
                    apiMessage = if (apiResults.isEmpty()) "Ничего не найдено. Проверьте интернет или попробуйте другое название." else "Найдено: ${apiResults.size}"
                }
            }, modifier = Modifier.weight(1f)) { Text("Найти через API") }
        }
        if (apiMessage.isNotEmpty()) Text(apiMessage, style = MaterialTheme.typography.bodySmall)
        if (apiResults.isNotEmpty()) {
            Text("Результаты Google Books", fontWeight = FontWeight.Bold)
            LazyColumn(Modifier.heightIn(max = 170.dp)) {
                items(apiResults) { item ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
                        Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            if (item.imageUrl.isNotBlank()) BookImage(item.imageUrl, Modifier.size(52.dp))
                            Column(Modifier.weight(1f).padding(start = 8.dp)) {
                                Text(item.title, fontWeight = FontWeight.Bold)
                                Text("Автор: ${item.author}", style = MaterialTheme.typography.bodySmall)
                                Text("Раздел: ${item.category}", style = MaterialTheme.typography.bodySmall)
                                Text(if (item.isElectronic) "Электронная версия доступна" else "Электронная версия не указана", style = MaterialTheme.typography.bodySmall)
                                if (item.description.isNotBlank()) {
                                    Text(item.description, maxLines = 2, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                            if (canEdit) TextButton(onClick = {
                                scope.launch { dao.addBook(Book(title = item.title, author = item.author, section = item.category, isElectronic = item.isElectronic, imageUrl = item.imageUrl, description = item.description)) }
                            }) { Text("Добавить") }
                        }
                    }
                }
            }
        }
        Text("Каталог книг (${books.size})", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(top = 8.dp, bottom = 4.dp))
        LazyColumn {
            items(books.filter { it.title.contains(search, true) || it.author.contains(search, true) || it.section.contains(search, true) }) { book ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        if (book.imageUrl.isNotBlank()) BookImage(book.imageUrl, Modifier.size(64.dp))
                        Column(Modifier.weight(1f).padding(start = 8.dp)) {
                            Text("${book.id}. ${book.title}", fontWeight = FontWeight.Bold)
                            Text("Автор: ${book.author}")
                            Text("Раздел: ${book.section}")
                            Text(if (book.isElectronic) "Электронная книга" else "Бумажная книга", color = MaterialTheme.colorScheme.primary)
                        }
                        if (canEdit) {
                            TextButton(onClick = { editBook = book; showDialog = true }) {
                                Text("Изменить")
                            }

                            TextButton(onClick = { scope.launch { dao.deleteBook(book) } }) {
                                Text("Удалить")
                            }
                        }
                    }
                }
            }
        }
    }
    if (showDialog) BookDialog(editBook, dao, onClose = { showDialog = false })
}

@Composable
fun BookImage(url: String, modifier: Modifier = Modifier) {
    AndroidView(factory = { context -> ImageView(context).apply { scaleType = ImageView.ScaleType.CENTER_CROP } },
        update = { view -> Picasso.get().load(url).placeholder(android.R.drawable.ic_menu_gallery).error(android.R.drawable.ic_menu_report_image).into(view) },
        modifier = modifier)
}

@Composable
fun BookDialog(book: Book?, dao: LibraryDao, onClose: () -> Unit) {
    val scope = rememberCoroutineScope()
    var title by remember { mutableStateOf(book?.title ?: "") }
    var author by remember { mutableStateOf(book?.author ?: "") }
    var section by remember { mutableStateOf(book?.section ?: "Художественная литература") }
    var electronic by remember { mutableStateOf(book?.isElectronic ?: false) }
    var image by remember { mutableStateOf(book?.imageUrl ?: "") }
    var description by remember { mutableStateOf(book?.description ?: "") }
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text(if (book == null) "Новая книга" else "Изменить книгу") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                OutlinedTextField(title, { title = it }, label = { Text("Название") })
                OutlinedTextField(author, { author = it }, label = { Text("Автор") })
                OutlinedTextField(section, { section = it }, label = { Text("Раздел") })
                OutlinedTextField(image, { image = it }, label = { Text("Ссылка на фото") })
                OutlinedTextField(description, { description = it }, label = { Text("Описание") })
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(electronic, { electronic = it })
                    Text("Электронная книга")
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (title.isNotBlank() && author.isNotBlank() && section.isNotBlank()) {
                    scope.launch {
                        val newBook = Book(id = book?.id ?: 0, title = title, author = author, section = section, isElectronic = electronic, imageUrl = image, description = description)
                        if (book == null) dao.addBook(newBook) else dao.updateBook(newBook)
                    }
                    onClose()
                }
            }) { Text("Сохранить") }
        },
        dismissButton = { TextButton(onClick = onClose) { Text("Отмена") } }
    )
}

@Composable
fun DirectoryScreen(dao: LibraryDao) {
    val sections by dao.getSections().collectAsState(initial = emptyList())
    val authors by dao.getAuthors().collectAsState(initial = emptyList())
    val books by dao.getBooks().collectAsState(initial = emptyList())

    LazyColumn(Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text("Разделы библиотеки", style = MaterialTheme.typography.titleLarge)
        }
        items(sections) { section ->
            val count = books.count { it.section == section.name }
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(Modifier.padding(12.dp)) {
                    Text(section.name, fontWeight = FontWeight.Bold)
                    Text("Книг: $count")
                }
            }
        }
        item {
            Text(
                "Авторы",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
        items(authors) { author ->
            val count = books.count { it.author == author.name }
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(Modifier.padding(12.dp)) {
                    Text(author.name, fontWeight = FontWeight.Bold)
                    Text("Книг автора: $count")
                }
            }
        }
    }
}

@Composable
fun SectionsScreen(dao: LibraryDao) {
    val sections by dao.getSections().collectAsState(initial = emptyList())
    val books by dao.getBooks().collectAsState(initial = emptyList())
    LazyColumn(Modifier.fillMaxSize().padding(16.dp)) {
        items(sections) { section ->
            val count = books.count { it.section == section.name }
            Card(Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text(section.name, style = MaterialTheme.typography.titleMedium)
                    Text("Книг в разделе: $count")
                    if (count > 0) books.filter { it.section == section.name }.forEach { Text("• ${it.title}") }
                    else Text("В этом разделе пока нет книг")
                }
            }
        }
    }
}

@Composable
fun AuthorsScreen(dao: LibraryDao) {
    val authors by dao.getAuthors().collectAsState(initial = emptyList())
    val books by dao.getBooks().collectAsState(initial = emptyList())
    LazyColumn(Modifier.fillMaxSize().padding(16.dp)) {
        items(authors) { author ->
            Card(Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text(author.name, style = MaterialTheme.typography.titleMedium)
                    val authorBooks = books.filter { it.author == author.name }
                    Text("Книг автора: ${authorBooks.size}")
                    authorBooks.forEach { Text("• ${it.title}") }
                }
            }
        }
    }
}

@Composable
fun ReadersScreen(dao: LibraryDao, role: String) {
    val readers by dao.getReaders().collectAsState(initial = emptyList())
    val loans by dao.getLoans().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var showDialog by remember { mutableStateOf(false) }
    var editReader by remember { mutableStateOf<Reader?>(null) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        if (role == "Библиотекарь") Button(onClick = { editReader = null; showDialog = true }) { Text("Добавить читателя") }
        LazyColumn {
            items(readers) { reader ->
                val active = loans.count { it.readerId == reader.id && !it.returned }
                Card(Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(reader.name, fontWeight = FontWeight.Bold)
                            Text("Номер читателя: ${reader.id}")
                            Text(reader.email)
                            Text("Книг на руках: $active")
                        }
                        if (role == "Библиотекарь") {
                            TextButton(onClick = { editReader = reader; showDialog = true }) {
                                Text("Изменить")
                            }

                            TextButton(onClick = { scope.launch { dao.deleteReader(reader) } }) {
                                Text("Удалить")
                            }
                        }
                    }
                }
            }
        }
    }
    if (showDialog) ReaderDialog(editReader, dao) { showDialog = false }
}

@Composable
fun ReaderDialog(reader: Reader?, dao: LibraryDao, onClose: () -> Unit) {
    val scope = rememberCoroutineScope()
    var name by remember { mutableStateOf(reader?.name ?: "") }
    var email by remember { mutableStateOf(reader?.email ?: "") }
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text(if (reader == null) "Новый читатель" else "Изменить читателя") },
        text = {
            Column {
                OutlinedTextField(name, { name = it }, label = { Text("ФИО") })
                OutlinedTextField(email, { email = it }, label = { Text("Почта") })
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (name.isNotBlank() && android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    scope.launch {
                        val value = Reader(id = reader?.id ?: 0, name = name, email = email)
                        if (reader == null) dao.addReader(value) else dao.updateReader(value)
                    }
                    onClose()
                }
            }) { Text("Сохранить") }
        },
        dismissButton = { TextButton(onClick = onClose) { Text("Отмена") } }
    )
}

@Composable
fun LoansScreen(dao: LibraryDao, role: String) {
    val books by dao.getBooks().collectAsState(initial = emptyList())
    val readers by dao.getReaders().collectAsState(initial = emptyList())
    val loans by dao.getLoans().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()

    var selectedBookId by remember { mutableStateOf<Int?>(null) }
    var selectedReaderId by remember { mutableStateOf<Int?>(null) }
    var bookMenuOpen by remember { mutableStateOf(false) }
    var readerMenuOpen by remember { mutableStateOf(false) }
    var days by remember { mutableStateOf("14") }
    var message by remember { mutableStateOf("") }

    val selectedBook = books.find { it.id == selectedBookId }
    val selectedReader = readers.find { it.id == selectedReaderId }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        if (role == "Библиотекарь") {
            Text("Выдать книгу", style = MaterialTheme.typography.titleLarge)

            Text("Книга", modifier = Modifier.padding(top = 8.dp))
            Box {
                OutlinedButton(
                    onClick = { bookMenuOpen = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(selectedBook?.let { "${it.title} (№ ${it.id})" } ?: "Выберите книгу")
                }
                DropdownMenu(
                    expanded = bookMenuOpen,
                    onDismissRequest = { bookMenuOpen = false }
                ) {
                    books.forEach { book ->
                        DropdownMenuItem(
                            text = { Text("${book.title} (№ ${book.id})") },
                            onClick = {
                                selectedBookId = book.id
                                bookMenuOpen = false
                            }
                        )
                    }
                }
            }

            Text("Студент / читатель", modifier = Modifier.padding(top = 8.dp))
            Box {
                OutlinedButton(
                    onClick = { readerMenuOpen = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(selectedReader?.let { "${it.name} (№ ${it.id})" } ?: "Выберите читателя")
                }
                DropdownMenu(
                    expanded = readerMenuOpen,
                    onDismissRequest = { readerMenuOpen = false }
                ) {
                    readers.forEach { reader ->
                        DropdownMenuItem(
                            text = { Text("${reader.name} (№ ${reader.id})") },
                            onClick = {
                                selectedReaderId = reader.id
                                readerMenuOpen = false
                            }
                        )
                    }
                }
            }
            if (readers.isEmpty()) {
                Text("Сначала добавьте читателя в разделе «Читатели».", color = MaterialTheme.colorScheme.error)
            }

            Text("Срок выдачи (дней)", modifier = Modifier.padding(top = 8.dp))
            OutlinedTextField(
                value = days,
                onValueChange = { days = it },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )

            Button(onClick = {
                val book = books.find { it.id == selectedBookId }
                val reader = readers.find { it.id == selectedReaderId }
                val overdue = loans.any {
                    it.readerId == reader?.id && !it.returned &&
                        System.currentTimeMillis() > it.returnDate + TimeUnit.DAYS.toMillis(60)
                }
                if (book == null || reader == null) {
                    message = "Выберите книгу и читателя"
                } else if (overdue) {
                    message = "Запрет выдачи: просрочка более 60 дней"
                } else if (days.toIntOrNull() == null || days.toInt() < 1) {
                    message = "Укажите правильный срок"
                } else {
                    val now = System.currentTimeMillis()
                    scope.launch {
                        dao.addLoan(
                            Loan(
                                bookId = book.id,
                                readerId = reader.id,
                                bookTitle = book.title,
                                readerName = reader.name,
                                issueDate = now,
                                returnDate = now + TimeUnit.DAYS.toMillis(days.toLong())
                            )
                        )
                    }
                    message = "Книга выдана"
                }
            }, modifier = Modifier.fillMaxWidth().padding(top = 10.dp)) {
                Text("Выдать книгу")
            }
            if (message.isNotEmpty()) {
                Text(message, color = MaterialTheme.colorScheme.primary)
            }
            Divider(Modifier.padding(vertical = 8.dp))
        }

        Text("Журнал выдачи", style = MaterialTheme.typography.titleLarge)
        LazyColumn {
            items(loans) { loan ->
                val lateDays = if (!loan.returned && System.currentTimeMillis() > loan.returnDate)
                    TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - loan.returnDate) else 0
                val fine = lateDays * 10
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text(loan.bookTitle, fontWeight = FontWeight.Bold)
                        Text("Читатель: ${loan.readerName} (№ ${loan.readerId})")
                        Text("Дата возврата: ${java.text.SimpleDateFormat("dd.MM.yyyy").format(java.util.Date(loan.returnDate))}")
                        if (loan.returned) Text("Книга возвращена", color = Color(0xFF2E7D32))
                        else if (lateDays > 0) Text("Просрочка: $lateDays дн. • Пеня: $fine руб.", color = MaterialTheme.colorScheme.error)
                        else Text("Книга на руках")
                        if (!loan.returned && role == "Библиотекарь") {
                            TextButton(onClick = { scope.launch { dao.updateLoan(loan.copy(returned = true)) } }) {
                                Text("Отметить возврат")
                            }
                        }
                    }
                }
            }
        }
    }
}
