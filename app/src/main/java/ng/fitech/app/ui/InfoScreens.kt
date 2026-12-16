package ng.fitech.app.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private const val PHONE = "08065271872"
private const val EMAIL = "fitechbot1@gmail.com"
private const val SITE = "https://fitechng.wordpress.com"

private data class Service(val title: String, val text: String)

private val services = listOf(
    Service("Web development", "Responsive websites and web applications that present your business professionally and serve customers effectively."),
    Service("Software & programming", "Custom software, business applications, portals and management systems built around your organisation."),
    Service("Networking", "LAN, Wi-Fi and structured cabling solutions that keep your people, devices and operations connected."),
    Service("Cybersecurity", "Practical protection for websites, networks and digital workflows, helping safeguard business information."),
    Service("AI & automation", "AI assistants, chatbots and workflow automation to reduce repetitive tasks and improve productivity."),
    Service("CCTV & surveillance", "Modern surveillance systems, including remote viewing options where supported, for better site monitoring.")
)

@Composable
fun Header(title: String, subtitle: String) {
    Row(
        Modifier.fillMaxWidth().background(FitechGradient).padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FitechLogo(size = 64.dp)
        Column(Modifier.padding(start = 16.dp)) {
            Text(title, style = MaterialTheme.typography.headlineSmall, color = Color.White)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = Color(0xFFE3ECF8), modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@Composable
fun ServicesScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Header("What we do", "Technology that works for you")
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            services.forEach { s ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text(s.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                        Text(s.text, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 4.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun AboutScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Header("Fitech Nig Ltd", "Innovating Technology, Connecting Possibilities.")
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                "We are a Future Intelligent Technology company delivering intelligent solutions across digital innovation, " +
                    "AI, automation, connectivity, security, energy and emerging technologies. ICT is one part of our wider vision.",
                style = MaterialTheme.typography.bodyLarge
            )
            OutlinedButton(
                onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("$SITE/about/"))) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.Language, contentDescription = null)
                Text("  Read more on our website")
            }
        }
    }
}

@Composable
fun ContactScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Header("Let's move your business forward", "Tell us what you need. Our team is ready to help.")
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$PHONE"))) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.Phone, contentDescription = null)
                Text("  Call 0806 527 1872")
            }
            OutlinedButton(
                onClick = { context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$EMAIL"))) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.Email, contentDescription = null)
                Text("  $EMAIL")
            }
            OutlinedButton(
                onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(SITE))) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.Language, contentDescription = null)
                Text("  fitechng.wordpress.com")
            }
            Button(
                onClick = {
                    val subject = Uri.encode("Project enquiry - Fitech Nig Ltd")
                    val body = Uri.encode(
                        "Hello Fitech Nig Ltd,\n\nI would like to make an enquiry about your services.\n\n" +
                            "Service of interest:\nProject location:\nBrief description of what I need:\n\nThank you."
                    )
                    context.startActivity(
                        Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$EMAIL?subject=$subject&body=$body"))
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("  Send a project enquiry")
            }
        }
    }
}
