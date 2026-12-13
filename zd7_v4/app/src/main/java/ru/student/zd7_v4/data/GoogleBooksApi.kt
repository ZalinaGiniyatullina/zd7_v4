package ru.student.zd7_v4.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

// Данные о книге, которые приходят из Google Books API
data class GoogleBook(
    val title: String,
    val author: String,
    val category: String,
    val description: String,
    val imageUrl: String,
    val isElectronic: Boolean
)

object GoogleBooksApi {

    // Для обычного публичного поиска ключ не обязателен.
    // При желании можно вставить сюда свой Google Books API key.
    private const val API_KEY = "AIzaSyAhvXE5PktZWX96MlESINw6YEiwvXdJWxw"

    suspend fun searchBooks(query: String): List<GoogleBook> = withContext(Dispatchers.IO) {
        val result = mutableListOf<GoogleBook>()

        if (query.isBlank()) {
            return@withContext result
        }

        var connection: HttpURLConnection? = null

        try {
            val encodedQuery = URLEncoder.encode(query, "UTF-8")
            var address = "https://www.googleapis.com/books/v1/volumes?q=$encodedQuery&maxResults=10&printType=books"

            if (API_KEY.isNotBlank()) {
                address += "&key=$API_KEY"
            }

            connection = URL(address).openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 15000
            connection.readTimeout = 15000

            val response = connection.inputStream.bufferedReader().use { it.readText() }
            val items = JSONObject(response).optJSONArray("items")

            if (items != null) {
                for (i in 0 until items.length()) {
                    val item = items.getJSONObject(i)
                    val volumeInfo = item.optJSONObject("volumeInfo") ?: JSONObject()

                    val authorsArray = volumeInfo.optJSONArray("authors")
                    val authors = mutableListOf<String>()

                    if (authorsArray != null) {
                        for (j in 0 until authorsArray.length()) {
                            authors.add(authorsArray.optString(j))
                        }
                    }

                    val categoriesArray = volumeInfo.optJSONArray("categories")
                    val category = if (categoriesArray != null && categoriesArray.length() > 0) {
                        categoriesArray.optString(0)
                    } else {
                        "Не указан"
                    }

                    val imageLinks = volumeInfo.optJSONObject("imageLinks")
                    var imageUrl = imageLinks?.optString("thumbnail", "") ?: ""
                    if (imageUrl.startsWith("http://")) {
                        imageUrl = imageUrl.replaceFirst("http://", "https://")
                    }

                    val accessInfo = item.optJSONObject("accessInfo") ?: JSONObject()
                    val epub = accessInfo.optJSONObject("epub") ?: JSONObject()
                    val pdf = accessInfo.optJSONObject("pdf") ?: JSONObject()
                    val isElectronic = epub.optBoolean("isAvailable", false) ||
                            pdf.optBoolean("isAvailable", false)

                    val description = volumeInfo.optString("description", "")
                        .replace(Regex("<[^>]*>"), " ")
                        .replace("&nbsp;", " ")
                        .replace("&quot;", "\"")
                        .replace("&amp;", "&")
                        .trim()

                    result.add(
                        GoogleBook(
                            title = volumeInfo.optString("title", "Без названия"),
                            author = authors.joinToString(", ").ifBlank { "Не указан" },
                            category = category,
                            description = description,
                            imageUrl = imageUrl,
                            isElectronic = isElectronic
                        )
                    )
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            connection?.disconnect()
        }

        result
    }
}
