package ni.edu.uam.rememberpay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ni.edu.uam.rememberpay.ui.theme.RememberPayTheme
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RememberPayTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PagoServiciosScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PagoServiciosScreen(modifier: Modifier = Modifier) {

    val servicios = listOf("Agua", "Luz", "Internet", "Cable")

    var servicioSeleccionado by remember { mutableStateOf(servicios[0]) }
    var expanded by remember { mutableStateOf(false) }

    var monto by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    // Estados para el DatePicker
    val datePickerState = rememberDatePickerState()
    var showDatePicker by remember { mutableStateOf(false) }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    val selectedDate = datePickerState.selectedDateMillis
                    if (selectedDate != null) {
                        val calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                        calendar.timeInMillis = selectedDate
                        val format = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        format.timeZone = TimeZone.getTimeZone("UTC")
                        fecha = format.format(calendar.time)
                    }
                    showDatePicker = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // 🔹 Título
        Text(
            text = "Pago de Servicios",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Selector de servicio
        Text("Seleccionar servicio")
        Box {
            OutlinedButton(onClick = { expanded = true }) {
                Text(servicioSeleccionado)
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                servicios.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            servicioSeleccionado = it
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Campo monto
        OutlinedTextField(
            value = monto,
            onValueChange = { monto = it },
            label = { Text("Monto pagado") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Campo fecha (Ahora con DatePicker)
        OutlinedTextField(
            value = fecha,
            onValueChange = { },
            label = { Text("Fecha de pago") },
            readOnly = true,
            trailingIcon = {
                IconButton(onClick = { showDatePicker = true }) {
                    Icon(imageVector = Icons.Default.DateRange, contentDescription = "Seleccionar fecha")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showDatePicker = true }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Botón guardar
        Button(
            onClick = {
                if (monto.isNotEmpty() && fecha.isNotEmpty()) {
                    mensaje = "Pago registrado correctamente"
                } else {
                    mensaje = "Complete todos los campos"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Mensaje dinámico
        Text(text = mensaje)

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Card resumen
        if (mensaje == "Pago registrado correctamente") {
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Resumen del pago")
                    Text("Servicio: $servicioSeleccionado")
                    Text("Monto: $monto")
                    Text("Fecha: $fecha")
                }
            }
        }
    }
}
