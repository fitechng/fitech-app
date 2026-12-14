package ng.fitech.app.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.viewinterop.AndroidView
import ng.fitech.app.data.Post

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostScreen(post: Post, onBack: () -> Unit) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(post.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val send = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, post.title)
                            putExtra(Intent.EXTRA_TEXT, "${post.title}\n${post.url}")
                        }
                        context.startActivity(Intent.createChooser(send, "Share post"))
                    }) { Icon(Icons.Filled.Share, contentDescription = "Share") }
                }
            )
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            PostBody(post)
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun PostBody(post: Post) {
    val html = """
        <html><head>
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <style>
          body { font-family: sans-serif; line-height: 1.6; padding: 16px; margin: 0; color: #1b2430; }
          img, video, iframe { max-width: 100%; height: auto; border-radius: 8px; }
          h1 { font-size: 1.4em; color: #2A3586; }
          a { color: #1F5FA0; }
          @media (prefers-color-scheme: dark) {
            body { background: #0F1D33; color: #E3E9F2; }
            h1 { color: #D9E6FB; }
            a { color: #8AB4F8; }
          }
        </style></head><body>
        <h1>${android.text.TextUtils.htmlEncode(post.title)}</h1>
        <p><small>${prettyDate(post.date)}</small></p>
        ${post.contentHtml}
        </body></html>
    """.trimIndent()

    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { ctx ->
            WebView(ctx).apply {
                settings.javaScriptEnabled = false
                webViewClient = object : WebViewClient() {
                    // Open links inside the post in the user's browser
                    override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                        ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(request.url.toString())))
                        return true
                    }
                }
                loadDataWithBaseURL("https://fitechng.wordpress.com", html, "text/html", "UTF-8", null)
            }
        }
    )
}
