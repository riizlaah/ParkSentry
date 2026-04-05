@file:OptIn(ExperimentalMaterial3Api::class)

package nr.dev.parksentrymobile2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import nr.dev.parksentrymobile2.ui.theme.ParkSentryMobile2Theme

class DetailTicketActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ParkSentryMobile2Theme {
                var explanation by remember { mutableStateOf("") }
                val pass = remember { TextFieldState() }
                val ctx = LocalContext.current
                val role = intent.getStringExtra("role") ?: "customer"
                val tabs = listOf("Detail", "Payment", "Appeal")
                var selectedTab by remember { mutableIntStateOf(0) }
                val launcher =
                    rememberLauncherForActivityResult(contract = ActivityResultContracts.PickVisualMedia()) { uri ->
                        run { uri?.let { } }
                    }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(12.dp)
                    ) {
                        Text(
                            "ParkSentry - Ticket Detail",
                            fontSize = MaterialTheme.typography.headlineMedium.fontSize,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(12.dp))
                        Column(Modifier.weight(1f)) {
                            LazyColumn(
                                Modifier
                                    .weight(1f)
                                    .padding(12.dp)
                            ) {
                                when (selectedTab) {
                                    0 -> item {
                                        Column(
                                            Modifier
                                                .fillMaxWidth()
                                                .shadow(1.dp, RoundedCornerShape(12.dp))
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(Color.White)
                                                .padding(16.dp)
                                                .clickable(onClick = {})
                                        ) {
                                            Text(
                                                "2026-01-01 - Approved",
                                                fontSize = MaterialTheme.typography.titleLarge.fontSize,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            Spacer(Modifier.height(12.dp))
                                            Text("Location : WP/A/1")
                                            Text("Violation Type : Overtime Parking")
                                            Text("Deadline : 2026-01-15")
                                        }
                                        Spacer(Modifier.height(24.dp))
                                        Box(
                                            Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 8.dp)
                                                .height(200.dp)
                                                .background(Color.Gray),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text("Image")
                                        }
                                        Box(
                                            Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 8.dp)
                                                .height(200.dp)
                                                .background(Color.Gray),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text("Image")
                                        }
                                        Box(
                                            Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 8.dp)
                                                .height(200.dp)
                                                .background(Color.Gray),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text("Image")
                                        }
                                    }

                                    1 -> item {
                                        Text("Payment Receipt")
                                        OutlinedButton({ launcher.launch(PickVisualMediaRequest()) }) {
                                            Text(
                                                "Select Media"
                                            )
                                        }
                                        Spacer(Modifier.height(8.dp))
                                        Box(
                                            Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 8.dp)
                                                .height(200.dp)
                                                .background(Color.Gray),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text("Image")
                                        }
                                        Spacer(Modifier.height(12.dp))
                                        Button(
                                            { finish() },
                                            modifier = Modifier.fillMaxWidth()
                                        ) { Text("Submit") }
                                    }

                                    2 -> item {
                                        Text("Explanation")
                                        OutlinedTextField(
                                            explanation,
                                            { explanation = it },
                                            modifier = Modifier.fillMaxWidth(),
                                            singleLine = false,
                                            maxLines = 5
                                        )
                                        Spacer(Modifier.height(8.dp))
                                        Text("Payment Receipt")
                                        OutlinedButton({ launcher.launch(PickVisualMediaRequest()) }) {
                                            Text(
                                                "Select Media"
                                            )
                                        }
                                        Box(
                                            Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 8.dp)
                                                .height(200.dp)
                                                .background(Color.Gray),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text("Image")
                                        }
                                        Spacer(Modifier.height(12.dp))
                                        Button(
                                            { finish() },
                                            modifier = Modifier.fillMaxWidth()
                                        ) { Text("Submit") }
                                    }
                                }

                            }
                            if (role == "customer") {
                                PrimaryTabRow(selectedTab) {
                                    tabs.forEachIndexed { i, name ->
                                        Tab(
                                            selectedTab == i,
                                            { selectedTab = i },
                                            modifier = Modifier.padding(12.dp)
                                        ) {
                                            Text(name)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}