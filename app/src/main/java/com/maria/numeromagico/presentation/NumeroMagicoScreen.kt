import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview  // ¡ESTE FALTA!
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NumeroMagicoScreen() {
    val viewModel = remember { MagicoViewModel() }
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Intentos restantes: ${state.intentos}",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = if (state.intentos < 3) Color.Red else Color.Black
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = state.mensaje,
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF6200EE)
        )

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedTextField(
            value = state.numeroIngresado,
            onValueChange = { viewModel.actualizarEntrada(it) },
            label = { Text("Escribe un número (1-100)") },
            enabled = !state.esGanador && !state.esPerdedor,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { viewModel.adivinar() },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            enabled = state.numeroIngresado.isNotEmpty() && !state.esGanador && !state.esPerdedor
        ) {
            Text("PROBAR SUERTE")
        }

        if (state.esGanador || state.esPerdedor) {
            TextButton(onClick = { viewModel.reiniciar() }) {
                Text("¿Jugar otra vez?", fontSize = 18.sp)
            }
        }
    }
}

@Preview(showBackground = true, name = "Estado Normal")
@Composable
fun PreviewNormal() {
    NumeroMagicoScreen()
}