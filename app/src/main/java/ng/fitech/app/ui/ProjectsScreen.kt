package ng.fitech.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.NetworkCheck
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SolarPower
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

private data class Solution(
    val title: String,
    val description: String,
    val outcome: String,
    val icon: ImageVector
)

private val solutions = listOf(
    Solution("AI & intelligent automation", "AI assistants, customer support experiences and workflow automation.", "Help teams respond faster and reduce repetitive work.", Icons.Filled.AutoAwesome),
    Solution("CCTV & security systems", "Surveillance planning, CCTV installation and connected security solutions.", "Improve visibility and monitoring across your premises.", Icons.Filled.Videocam),
    Solution("Solar & backup power", "Solar panels, inverter systems, battery backup and related electrical solutions.", "Support more dependable power for homes and organisations.", Icons.Filled.SolarPower),
    Solution("Networking & connectivity", "LAN, Wi-Fi, routers, switches, fibre and internet connectivity setup.", "Connect people, devices and business operations reliably.", Icons.Filled.NetworkCheck),
    Solution("Websites & software", "Business websites, web applications and tailored software solutions.", "Give customers a clear digital presence and useful online tools.", Icons.Filled.Language),
    Solution("Electrical & smart technology", "Electrical installations and selected smart-home integrations.", "Make spaces more connected, convenient and functional.", Icons.Filled.Bolt),
    Solution("Cybersecurity", "Practical security guidance and protection for digital systems.", "Strengthen awareness and reduce avoidable digital risks.", Icons.Filled.Security)
)

@Composable
fun ProjectsScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Header("Our solutions", "Technology designed around real needs")
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Explore the types of solutions Fitech Nig Ltd provides. This showcase describes our service capabilities; it does not imply that every example is a completed client project.",
                style = MaterialTheme.typography.bodyMedium
            )
            solutions.forEach { item ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Icon(
                            item.icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            item.title,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                        Text(
                            item.description,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        Text(
                            "How it helps",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.padding(top = 10.dp)
                        )
                        Text(item.outcome, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
