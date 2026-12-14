package ng.fitech.app.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class BlogViewModel : ViewModel() {

    var posts by mutableStateOf<List<Post>>(emptyList()); private set
    var loading by mutableStateOf(false); private set
    var error by mutableStateOf<String?>(null); private set
    var hasMore by mutableStateOf(false); private set
    var query by mutableStateOf(""); private set

    private var page = 0

    init { refresh() }

    fun refresh() {
        page = 0
        posts = emptyList()
        loadNext()
    }

    fun search(text: String) {
        query = text
        refresh()
    }

    fun loadNext() {
        if (loading) return
        loading = true
        error = null
        viewModelScope.launch {
            try {
                val result = BlogRepository.loadPosts(page + 1, query = query)
                page += 1
                posts = posts + result.posts
                hasMore = result.hasMore
            } catch (e: Exception) {
                error = "Couldn't load posts. Check your internet connection and try again."
            } finally {
                loading = false
            }
        }
    }
}
