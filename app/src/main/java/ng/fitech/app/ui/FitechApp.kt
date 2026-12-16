package ng.fitech.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Workspaces
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import ng.fitech.app.data.BlogViewModel
import ng.fitech.app.data.Post

private enum class Tab(val label: String, val icon: ImageVector) {
    Blog("Blog", Icons.Filled.Article),
    AI("Fitech AI", Icons.Filled.SmartToy),
    Services("Services", Icons.Filled.Build),
    Projects("Projects", Icons.Filled.Workspaces),
    About("About", Icons.Filled.Info),
    Contact("Contact", Icons.Filled.Phone)
}

@Composable
fun FitechApp(vm: BlogViewModel = viewModel()) {
    var tab by rememberSaveable { mutableStateOf(Tab.Blog) }
    var openPost by remember { mutableStateOf<Post?>(null) }

    val post = openPost
    if (post != null) {
        BackHandler { openPost = null }
        PostScreen(post = post, onBack = { openPost = null })
        return
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                Tab.entries.forEach { t ->
                    NavigationBarItem(
                        selected = tab == t,
                        onClick = { tab = t },
                        icon = { Icon(t.icon, contentDescription = t.label) },
                        label = { Text(t.label) }
                    )
                }
            }
        }
    ) { padding ->
        val m = Modifier.padding(padding)
        when (tab) {
            Tab.Blog -> BlogScreen(vm, onOpen = { openPost = it }, modifier = m)
            Tab.AI -> AiScreen(m)
            Tab.Services -> ServicesScreen(m)
            Tab.Projects -> ProjectsScreen(m)
            Tab.About -> AboutScreen(m)
            Tab.Contact -> ContactScreen(m)
        }
    }
}
