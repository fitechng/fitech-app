package ng.fitech.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Workspaces
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ng.fitech.app.data.BlogViewModel
import ng.fitech.app.data.Post

private enum class Tab(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Filled.Home),
    Blog("Blog", Icons.Filled.Article),
    Services("Services", Icons.Filled.Build),
    Projects("Projects", Icons.Filled.Workspaces),
    More("More", Icons.Filled.MoreHoriz)
}

@Composable
fun FitechApp(vm: BlogViewModel = viewModel()) {
    var tab by rememberSaveable { mutableStateOf(Tab.Home) }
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
            Tab.Home -> HomeScreen(
                vm = vm,
                modifier = m,
                onBlog = { tab = Tab.Blog },
                onServices = { tab = Tab.Services },
                onProjects = { tab = Tab.Projects },
                onMore = { tab = Tab.More },
                onOpenPost = { openPost = it }
            )
            Tab.Blog -> BlogScreen(vm, onOpen = { openPost = it }, modifier = m)
            Tab.Services -> ServicesScreen(m)
            Tab.Projects -> ProjectsScreen(m)
            Tab.More -> MoreScreen(modifier = m)
        }
    }
}

private object MoreDestination {
    const val MENU = 0
    const val AI = 1
    const val ABOUT = 2
    const val CONTACT = 3
}

@Composable
private fun MoreScreen(modifier: Modifier = Modifier) {
    var destination by rememberSaveable { mutableStateOf(MoreDestination.MENU) }
    BackHandler(enabled = destination != MoreDestination.MENU) {
        destination = MoreDestination.MENU
    }

    when (destination) {
        MoreDestination.AI -> Column(modifier.fillMaxSize()) {
            androidx.compose.material3.TextButton(onClick = { destination = MoreDestination.MENU }) {
                Text("← Back")
            }
            AiScreen(Modifier.weight(1f))
        }
        MoreDestination.ABOUT -> Column(modifier.fillMaxSize()) {
            androidx.compose.material3.TextButton(onClick = { destination = MoreDestination.MENU }) {
                Text("← Back")
            }
            AboutScreen(Modifier.weight(1f))
        }
        MoreDestination.CONTACT -> Column(modifier.fillMaxSize()) {
            androidx.compose.material3.TextButton(onClick = { destination = MoreDestination.MENU }) {
                Text("← Back")
            }
            ContactScreen(Modifier.weight(1f))
        }
        else -> Column(
            modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Header("More from Fitech", "Company information and ways to connect")
            MoreLink("Fitech AI", "Ask questions and explore technology topics") {
                destination = MoreDestination.AI
            }
            MoreLink("About Fitech", "Learn about our company and vision") {
                destination = MoreDestination.ABOUT
            }
            MoreLink("Contact us", "Call, email or send a project enquiry") {
                destination = MoreDestination.CONTACT
            }
        }
    }
}

@Composable
private fun MoreLink(title: String, description: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text(description, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@Composable
private fun HomeScreen(
    vm: BlogViewModel,
    modifier: Modifier = Modifier,
    onBlog: () -> Unit,
    onServices: () -> Unit,
    onProjects: () -> Unit,
    onMore: () -> Unit,
    onOpenPost: (Post) -> Unit
) {
    Column(
        modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 20.dp)
    ) {
        Column(Modifier.fillMaxWidth().background(FitechGradient).padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                FitechLogo(size = 64.dp)
                Column(Modifier.padding(start = 14.dp)) {
                    Text("Fitech Nig Ltd", style = MaterialTheme.typography.headlineSmall, color = Color.White)
                    Text("Innovating Technology, Connecting Possibilities.", style = MaterialTheme.typography.bodySmall, color = androidx.compose.ui.graphics.Color.White)
                }
            }
            Text(
                "Technology solutions for real-world needs.",
                style = MaterialTheme.typography.headlineMedium,
                color = androidx.compose.ui.graphics.Color.White,
                modifier = Modifier.padding(top = 22.dp)
            )
            Text(
                "Explore digital innovation, software, connectivity, security and energy solutions from one place.",
                style = MaterialTheme.typography.bodyLarge,
                color = androidx.compose.ui.graphics.Color.White,
                modifier = Modifier.padding(top = 8.dp)
            )
            Button(onClick = onServices, modifier = Modifier.padding(top = 16.dp)) {
                Text("Explore our services")
            }
        }

        Column(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Explore Fitech", style = MaterialTheme.typography.titleLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HomeAction("Services", "What we offer", onServices, Modifier.weight(1f))
                HomeAction("Projects", "Our solutions", onProjects, Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HomeAction("Blog", "News and insights", onBlog, Modifier.weight(1f))
                HomeAction("More", "AI, about and contact", onMore, Modifier.weight(1f))
            }

            Spacer(Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Latest from the blog", style = MaterialTheme.typography.titleLarge)
                androidx.compose.material3.TextButton(onClick = onBlog) { Text("View all") }
            }

            when {
                vm.posts.isNotEmpty() -> vm.posts.take(3).forEach { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onOpenPost(item) },
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(item.title, style = MaterialTheme.typography.titleMedium)
                            if (item.excerpt.isNotBlank()) {
                                Text(
                                    item.excerpt,
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 2,
                                    modifier = Modifier.padding(top = 5.dp)
                                )
                            }
                            Text(
                                "Read article",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.labelLarge,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }
                }
                vm.loading -> Text("Loading the latest articles…", style = MaterialTheme.typography.bodyMedium)
                vm.error != null -> {
                    Text("The blog is temporarily unavailable.", style = MaterialTheme.typography.bodyMedium)
                    OutlinedButton(onClick = { vm.refresh() }) { Text("Try again") }
                }
                else -> Text("New articles will appear here when available.", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun HomeAction(title: String, description: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(Modifier.padding(14.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(description, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 4.dp))
        }
    }
}
