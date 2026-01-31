import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

data class NumeroMagicoState(
    val numeroIngresado: String = "",
    val mensaje: String = "¡Adivina el número mágico!",
    val intentos: Int = 6,
    val esGanador: Boolean = false,
    val esPerdedor: Boolean = false
)

class MagicoViewModel : ViewModel() {
    private var numeroOculto = (1..100).random()

    private val _state = MutableStateFlow(NumeroMagicoState())
    val state = _state.asStateFlow()

    fun actualizarEntrada(valor: String) {

        if (valor.all { it.isDigit() } && valor.length <= 3) {
            _state.update { it.copy(numeroIngresado = valor) }
        }
    }

    fun adivinar() {
        val numero = _state.value.numeroIngresado.toIntOrNull() ?: return
        val distancia = kotlin.math.abs(numero - numeroOculto)

        _state.update { actual ->
            val nuevosIntentos = actual.intentos - 1

            when {
                numero == numeroOculto ->
                    actual.copy(mensaje = "¡MÁGICO! Era el $numeroOculto", esGanador = true)

                nuevosIntentos <= 0 ->
                    actual.copy(mensaje = "¡Perdiste! El número era $numeroOculto", esPerdedor = true, intentos = 0)

                else -> {
                    val pista = when {
                        distancia <= 5 -> "¡HIRVIENDO! (Muy cerca)"
                        distancia <= 15 -> "¡Caliente!"
                        distancia <= 30 -> "Tibio..."
                        else -> "Frío... (Muy lejos)"
                    }
                    val direccion = if (numero < numeroOculto) "Más alto ↑" else "Más bajo ↓"
                    actual.copy(

                        mensaje = "$pista\n$direccion",
                        intentos = nuevosIntentos,
                        numeroIngresado = ""
                    )
                }
            }
        }
    }

    fun reiniciar() {
        numeroOculto = Random.nextInt(1, 101)
        _state.value = NumeroMagicoState()
    }
}