package ng.fitech.app.data

import android.text.Html
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

/**
 * Reads posts from the public WordPress.com REST API.
 * No login or API key is needed for a public blog.
 */
object BlogRepository {

    const val SITE = "fitechng.wordpress.com"
    private const val API = "https://public-api.wordpress.com/rest/v1.1/sites/$SITE/posts"
    private const val FIELDS = "ID,title,date,excerpt,content,featured_image,post_thumbnail,URL"

    data class Page(val posts: List<Post>, val hasMore: Boolean)

    suspend fun loadPosts(page: Int, perPage: Int = 10, query: String? = null): Page =
        withContext(Dispatchers.IO) {
            val q = StringBuilder("$API?number=$perPage&page=$page&fields=$FIELDS&type=post&status=publish")
            if (!query.isNullOrBlank()) q.append("&search=").append(java.net.URLEncoder.encode(query, "UTF-8"))

            val conn = (URL(q.toString()).openConnection() as HttpURLConnection).apply {
                connectTimeout = 15_000
                readTimeout = 20_000
                setRequestProperty("Accept", "application/json")
            }
            try {
                if (conn.responseCode !in 200..299) error("Server returned ${conn.responseCode}")
                val body = conn.inputStream.bufferedReader().use { it.readText() }
                val json = JSONObject(body)
                val arr = json.getJSONArray("posts")
                val found = json.optInt("found", arr.length())
                val posts = (0 until arr.length()).map { i ->
                    val o = arr.getJSONObject(i)
                    val thumb = o.optJSONObject("post_thumbnail")?.optString("URL")
                    val featured = o.optString("featured_image")
                    Post(
                        id = o.getLong("ID"),
                        title = clean(o.optString("title")),
                        date = o.optString("date"),
                        excerpt = clean(o.optString("excerpt")),
                        contentHtml = o.optString("content"),
                        imageUrl = (thumb?.takeIf { it.isNotBlank() } ?: featured).takeIf { it.isNotBlank() },
                        url = o.optString("URL")
                    )
                }
                Page(posts, hasMore = page * perPage < found)
            } finally {
                conn.disconnect()
            }
        }

    private fun clean(html: String): String =
        Html.fromHtml(html, Html.FROM_HTML_MODE_COMPACT).toString().trim()
}
