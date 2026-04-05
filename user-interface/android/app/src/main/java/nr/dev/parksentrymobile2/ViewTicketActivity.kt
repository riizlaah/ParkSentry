package nr.dev.parksentrymobile2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import nr.dev.parksentrymobile2.ui.theme.ParkSentryMobile2Theme

class ViewTicketActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ParkSentryMobile2Theme {
                var username by remember { mutableStateOf("") }
                val pass = remember { TextFieldState() }
                val ctx = LocalContext.current
                val role = intent.getStringExtra("role") ?: "customer"

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(12.dp)) {
                        Text(
                            "ParkSentry - View Ticket",
                            fontSize = MaterialTheme.typography.headlineMedium.fontSize,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(48.dp))
                        if (role == "officer") Button(
                            {
                                val intent = Intent(ctx, SubmitTicketActivity::class.java)
                                ctx.startActivity(intent)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("New Report") }
                        LazyColumn(Modifier
                            .weight(1f)
                            .padding(12.dp)) {
                            item {
                                Column(
                                    Modifier
                                        .fillMaxWidth()
                                        .shadow(1.dp, RoundedCornerShape(12.dp))
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color.White)
                                        .padding(16.dp)
                                        .clickable(onClick = {
                                            val intent = Intent(ctx, DetailTicketActivity::class.java)
                                            intent.putExtra("role", role)
                                            ctx.startActivity(intent)
                                        })
                                ) {
                                    Text("2026-01-01 - Approved", fontSize = MaterialTheme.typography.titleLarge.fontSize, fontWeight = FontWeight.SemiBold)
                                    Spacer(Modifier.height(12.dp))
                                    Text("Location : WP/A/1")
                                    Text("Violation Type : Overtime Parking")
                                    Text("Deadline : 2026-01-15")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}