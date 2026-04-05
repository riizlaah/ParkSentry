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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import nr.dev.parksentrymobile2.ui.theme.ParkSentryMobile2Theme

class SubmitTicketActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ParkSentryMobile2Theme {
                var explanation by remember { mutableStateOf("") }
                var agreed by remember { mutableStateOf(false) }
                var licensePlate by remember { mutableStateOf("") }
                var brand by remember { mutableStateOf("") }
                var vehicleType by remember { mutableStateOf("") }
                val lots = listOf("WP", "EP")
                var parkingLot by remember { mutableStateOf(lots[0]) }
                var parkingLotOpened by remember { mutableStateOf(false) }
                val blocks = listOf("A", "B", "C", "D", "E", "F")
                var block by remember { mutableStateOf(blocks[0]) }
                var blockOpened by remember { mutableStateOf(false) }
                val types = listOf("Overtime Parking", "Unauthorized Parking", "Wrong Parking Category", "Wrong Positional Parking")
                var type by remember { mutableStateOf(types[0]) }
                var typeOpened by remember { mutableStateOf(false) }
                var spot by remember { mutableStateOf("") }
                val launcher = rememberLauncherForActivityResult(contract = ActivityResultContracts.PickVisualMedia()) {
                        uri -> run { uri?.let {  } }
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(12.dp)) {
                        Text(
                            "ParkSentry - Submit Report",
                            fontSize = MaterialTheme.typography.headlineMedium.fontSize,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        LazyColumn(Modifier
                            .weight(1f)
                            .padding(12.dp)) {
                            item {
                                Text("Location")
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Box(Modifier.weight(1f)) {
                                        OutlinedButton({parkingLotOpened = !parkingLotOpened}, modifier = Modifier.fillMaxSize(), shape = RectangleShape) {
                                            Text(parkingLot)
                                        }
                                        DropdownMenu(parkingLotOpened, {parkingLotOpened = false}) {
                                            lots.forEach { name ->
                                                DropdownMenuItem({Text(name)}, {
                                                    parkingLot = name
                                                    parkingLotOpened = false
                                                })
                                            }
                                        }
                                    }
                                    Box(Modifier.weight(1f)) {
                                        OutlinedButton({blockOpened = !blockOpened}, modifier = Modifier.fillMaxSize(), shape = RectangleShape) {
                                            Text(block)
                                        }
                                        DropdownMenu(blockOpened, {blockOpened = false}) {
                                            blocks.forEach { name ->
                                                DropdownMenuItem({Text(name)}, {
                                                    block = name
                                                    blockOpened = false
                                                })
                                            }
                                        }
                                    }
                                    OutlinedTextField(spot, {spot = it}, singleLine = true, modifier = Modifier.weight(1f), label = {Text("Spot")})
                                }
                                Spacer(Modifier.height(12.dp))
                                Text("Violation Type")
                                Box {
                                    OutlinedButton({typeOpened = !typeOpened}, shape = RectangleShape) {
                                        Text(type)
                                    }
                                    DropdownMenu(typeOpened, {typeOpened = false}) {
                                        types.forEach { name ->
                                            DropdownMenuItem({Text(name)}, {
                                                type = name
                                                typeOpened = false
                                            })
                                        }
                                    }
                                }
                                Spacer(Modifier.height(12.dp))
                                Text("Vehicle")
                                Column(Modifier.padding(horizontal = 24.dp)) {
                                    Text("License Plate")
                                    OutlinedTextField(licensePlate, {licensePlate = it}, modifier = Modifier.fillMaxWidth(), singleLine = true)
                                    Spacer(Modifier.height(8.dp))
                                    Text("Brand")
                                    OutlinedTextField(brand, {brand = it}, modifier = Modifier.fillMaxWidth(), singleLine = true)
                                    Spacer(Modifier.height(8.dp))
                                    Text("Type")
                                    OutlinedTextField(vehicleType, {vehicleType = it}, modifier = Modifier.fillMaxWidth(), singleLine = true)
                                }
                                Spacer(Modifier.height(12.dp))
                                Text("Explanation")
                                OutlinedTextField(
                                    explanation,
                                    { explanation = it },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = false,
                                    maxLines = 5
                                )
                                Spacer(Modifier.height(12.dp))
                                Text("Evidences")
                                OutlinedButton({launcher.launch(PickVisualMediaRequest())}) { Text("Select Media") }
//                                Box(
//                                    Modifier
//                                        .fillMaxWidth()
//                                        .padding(vertical = 8.dp)
//                                        .height(200.dp)
//                                        .background(Color.Gray),
//                                    contentAlignment = Alignment.Center
//                                ) {
//                                    Text("Image")
//                                }
                                Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(agreed, {agreed = it})
                                    Text("I declare that all data above are valid and will take responsibility of submitted data")
                                }
                                Button({finish()}, modifier = Modifier.fillMaxWidth(), contentPadding = PaddingValues(12.dp)) { Text("Submit") }
                                Spacer(Modifier.height(12.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}