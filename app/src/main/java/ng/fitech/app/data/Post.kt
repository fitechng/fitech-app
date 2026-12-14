package ng.fitech.app.data

data class Post(
    val id: Long,
    val title: String,
    val date: String,        // ISO-8601 from WordPress, e.g. 2026-12-10T09:30:00+01:00
    val excerpt: String,     // plain text
    val contentHtml: String, // full post body as HTML
    val imageUrl: String?,
    val url: String
)
