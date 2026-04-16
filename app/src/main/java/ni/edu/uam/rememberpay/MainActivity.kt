package ni.edu.uam.rememberpay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ni.edu.uam.rememberpay.ui.theme.RememberPayTheme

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

@Composable
fun PagoServiciosScreen(modifier: Modifier = Modifier) {

    val servicios = listOf("Agua", "Luz", "Internet", "Cable")

    var servicioSeleccionado by remember { mutableStateOf(servicios[0]) }
    var expanded by remember { mutableStateOf(false) }

    var monto by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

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

        // 🔹 Campo fecha
        OutlinedTextField(
            value = fecha,
            onValueChange = { fecha = it },
            label = { Text("Fecha de pago") },
            modifier = Modifier.fillMaxWidth()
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