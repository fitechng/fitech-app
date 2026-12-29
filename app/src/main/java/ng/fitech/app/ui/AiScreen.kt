package ng.fitech.app.ui

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

private const val FITCH_AI_ENDPOINT = "https://fitech-ai.fitechbot1.workers.dev/api/chat"
private const val MAX_HISTORY_ITEMS = 8
private const val MAX_STORED_MESSAGES = 100
private const val MAX_MESSAGE_LENGTH = 4000
private const val CHAT_PREFS = "fitech_ai_chat"
private const val CHAT_MESSAGES_KEY = "messages"

private data class ChatMessage(val role: String, val content: String)

@Composable
fun AiScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current.applicationContext
    val messages = remember { mutableStateListOf<ChatMessage>().apply { addAll(loadChatMessages(context)) } }
    var draft by rememberSaveable { mutableStateOf("") }
    var sending by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    val clipboard = LocalClipboardManager.current

    LaunchedEffect(messages.size) {
        saveChatMessages(context, messages)
    }

    LaunchedEffect(messages.size, sending) {
        val last = messages.size + if (sending) 1 else 0
        if (last > 0) listState.animateScrollToItem(last)
    }

    Column(modifier.fillMaxSize().imePadding().background(MaterialTheme.colorScheme.background)) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(Modifier.size(46.dp), shape = RoundedCornerShape(15.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Filled.AutoAwesome, "Fitech AI", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(26.dp))
                }
            }
            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                Text("Fitech AI", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(7.dp).background(Color(0xFF20B26B), CircleShape))
                    Text("  Future Intelligent Technology assistant", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            IconButton(onClick = { messages.clear(); error = null; draft = "" }) {
                Icon(Icons.Filled.Add, contentDescription = "Start a new chat")
            }
        }

        if (messages.isEmpty()) {
            Column(
                Modifier.weight(1f).fillMaxWidth().padding(horizontal = 22.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(Modifier.size(76.dp), shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.AutoAwesome, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(38.dp))
                    }
                }
                Spacer(Modifier.height(18.dp))
                Text("Hello! I'm Fitech AI.", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Ask me about Fitech Nig Ltd services, technology, projects or how we can help you.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(20.dp))
                listOf("What services does Fitech offer?", "I need a CCTV installation", "Tell me about solar solutions").forEach { prompt ->
                    AssistChip(onClick = { draft = prompt }, label = { Text(prompt) }, modifier = Modifier.padding(vertical = 4.dp))
                }
            }
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { message ->
                    val user = message.role == "user"
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (user) Arrangement.End else Arrangement.Start) {
                        Card(
                            Modifier.fillMaxWidth(0.88f),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = if (user) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Column(Modifier.padding(14.dp)) {
                                Text(message.content, color = if (user) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyLarge)
                                if (!user) TextButton(onClick = { clipboard.setText(AnnotatedString(message.content)) }, modifier = Modifier.align(Alignment.End)) { Text("Copy") }
                            }
                        }
                    }
                }
                if (sending) {
                    item {
                        Row(Modifier.padding(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
                            Text("  Fitech AI is thinking...", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }

        error?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(horizontal = 18.dp, vertical = 4.dp)) }

        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp), verticalAlignment = Alignment.Bottom) {
            OutlinedTextField(
                value = draft,
                onValueChange = { if (it.length <= MAX_MESSAGE_LENGTH) draft = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Message Fitech AI...") },
                shape = RoundedCornerShape(24.dp),
                maxLines = 4,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = {
                    if (!sending && draft.isNotBlank()) {
                        val text = draft.trim(); draft = ""
                        sendFitechMessage(text, messages, scope, { sending = it }, { error = it })
                    }
                })
            )
            Spacer(Modifier.width(8.dp))
            Surface(Modifier.size(52.dp), shape = CircleShape, color = MaterialTheme.colorScheme.primary) {
                IconButton(enabled = !sending && draft.isNotBlank(), onClick = {
                    val text = draft.trim(); draft = ""
                    sendFitechMessage(text, messages, scope, { sending = it }, { error = it })
                }) { Icon(Icons.Filled.Send, "Send message", tint = MaterialTheme.colorScheme.onPrimary) }
            }
        }
        Spacer(Modifier.windowInsetsBottomHeight(WindowInsets.navigationBars))
    }
}

private fun loadChatMessages(context: Context): List<ChatMessage> {
    return try {
        val raw = context.getSharedPreferences(CHAT_PREFS, Context.MODE_PRIVATE)
            .getString(CHAT_MESSAGES_KEY, null) ?: return emptyList()
        val json = JSONArray(raw)
        val start = (json.length() - MAX_STORED_MESSAGES).coerceAtLeast(0)
        buildList {
            for (index in start until json.length()) {
                val item = json.optJSONObject(index) ?: continue
                val role = item.optString("role")
                val content = item.optString("content")
                if ((role == "user" || role == "assistant") && content.isNotBlank()) {
                    add(ChatMessage(role, content))
                }
            }
        }
    } catch (_: Exception) {
        emptyList()
    }
}

private fun saveChatMessages(context: Context, messages: List<ChatMessage>) {
    val json = JSONArray()
    messages.takeLast(MAX_STORED_MESSAGES).forEach { message ->
        json.put(JSONObject().put("role", message.role).put("content", message.content))
    }
    context.getSharedPreferences(CHAT_PREFS, Context.MODE_PRIVATE)
        .edit().putString(CHAT_MESSAGES_KEY, json.toString()).apply()
}

private fun sendFitechMessage(
    text: String,
    messages: MutableList<ChatMessage>,
    scope: CoroutineScope,
    setSending: (Boolean) -> Unit,
    setError: (String?) -> Unit
) {
    if (text.isBlank() || text.length > MAX_MESSAGE_LENGTH) return
    val history = messages.takeLast(MAX_HISTORY_ITEMS).map { it.copy() }
    messages.add(ChatMessage("user", text))
    setSending(true)
    setError(null)
    scope.launch {
        try {
            val reply = withContext(Dispatchers.IO) {
                val connection = (URL(FITCH_AI_ENDPOINT).openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    connectTimeout = 20000
                    readTimeout = 60000
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json; charset=utf-8")
                    setRequestProperty("Accept", "application/json")
                }
                try {
                    val historyJson = JSONArray().apply {
                        history.forEach { put(JSONObject().put("role", it.role).put("content", it.content)) }
                    }
                    val body = JSONObject().put("message", text).put("history", historyJson).toString()
                    connection.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
                    val status = connection.responseCode
                    val stream = if (status in 200..299) connection.inputStream else connection.errorStream
                    val response = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()
                    val json = JSONObject(response.ifBlank { "{}" })
                    if (status !in 200..299) throw IllegalStateException(json.optString("error").ifBlank { "Fitech AI is temporarily unavailable. Please try again." })
                    json.optString("reply").takeIf { it.isNotBlank() } ?: throw IllegalStateException("Fitech AI returned an empty response. Please try again.")
                } finally {
                    connection.disconnect()
                }
            }
            messages.add(ChatMessage("assistant", reply))
        } catch (e: Exception) {
            setError(e.message ?: "Couldn't connect to Fitech AI. Check your internet connection and try again.")
        } finally {
            setSending(false)
        }
    }
}
