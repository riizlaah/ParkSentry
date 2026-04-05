package nr.dev.parksentrymobile2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import nr.dev.parksentrymobile2.ui.theme.ParkSentryMobile2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ParkSentryMobile2Theme {
                var username by remember { mutableStateOf("") }
                val pass = remember { TextFieldState() }
                val ctx = LocalContext.current

                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    Column(Modifier.fillMaxSize().padding(innerPadding).padding(12.dp)) {
                        Text("ParkSentry - Login", fontSize = MaterialTheme.typography.headlineLarge.fontSize, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(48.dp))
                        Text("Username")
                        OutlinedTextField(username, {username = it}, singleLine = true, modifier = Modifier.fillMaxWidth())
                        Spacer(Modifier.height(12.dp))
                        Text("Password")
                        BasicSecureTextField(pass, modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray,
                            RoundedCornerShape(8.dp)
                        ).padding(16.dp))
                        Spacer(Modifier.height(24.dp))
                        Button({
                            if(username != "officer" && username != "customer") return@Button
                            if(pass.text.isEmpty()) return@Button
                            val intent = Intent(ctx, ViewTicketActivity::class.java)
                            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                            intent.putExtra("role", username)
                            ctx.startActivity(intent)
                        }, modifier = Modifier.fillMaxWidth()) {
                            Text("Sign In")
                        }
                    }
                }
            }
        }
    }
}
