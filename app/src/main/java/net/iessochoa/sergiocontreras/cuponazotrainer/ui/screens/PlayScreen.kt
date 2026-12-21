package net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.cuponazotrainer.R
import net.iessochoa.sergiocontreras.cuponazotrainer.data.NumerosInMemoryRepository
import net.iessochoa.sergiocontreras.cuponazotrainer.model.Pregunta
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.components.NumeroCupon
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.components.imagen
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.theme.CuponazoTrainerTheme
import kotlin.random.Random

private val Verde = Color(0xFF2E7D32)

/**
 * Test: se muestra una terminación al azar como número de cupón (000XX) y hay
 * que elegir su nombre entre 4 opciones. La imagen del mote se revela al responder.
 *
 * El estado se guarda con [rememberSaveable] (semilla de la pregunta, opción
 * elegida y puntuación), así que sobrevive a rotaciones.
 */
@Composable
fun PlayScreen(
    modifier: Modifier = Modifier
) {
    // La pregunta se deriva de la semilla: guardar un Long basta para recuperarla.
    var semilla by rememberSaveable { mutableStateOf(Random.nextLong()) }
    var elegida by rememberSaveable { mutableStateOf<Int?>(null) } // numero de la terminación pulsada
    var aciertos by rememberSaveable { mutableStateOf(0) }
    var respondidas by rememberSaveable { mutableStateOf(0) }

    val pregunta = remember(semilla) {
        NumerosInMemoryRepository.generarPregunta(random = Random(semilla))
    }

    PlayContent(
        pregunta = pregunta,
        elegida = elegida,
        aciertos = aciertos,
        respondidas = respondidas,
        onOpcionClick = { numero ->
            if (elegida == null) {
                elegida = numero
                respondidas++
                if (numero == pregunta.correcta.numero) aciertos++
            }
        },
        onSiguiente = {
            semilla = Random.nextLong()
            elegida = null
        },
        modifier = modifier
    )
}

@Composable
private fun PlayContent(
    pregunta: Pregunta,
    elegida: Int?,
    aciertos: Int,
    respondidas: Int,
    onOpcionClick: (Int) -> Unit,
    onSiguiente: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.play_score, aciertos, respondidas),
            style = MaterialTheme.typography.titleMedium
        )

        NumeroCupon(codigo = pregunta.correcta.codigo)

        Text(
            text = stringResource(R.string.play_question),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )

        pregunta.opciones.forEach { opcion ->
            val esCorrecta = opcion.numero == pregunta.correcta.numero
            val esElegida = opcion.numero == elegida
            // Tras responder: la correcta en verde y, si fallaste, la elegida en rojo.
            val colores = when {
                elegida == null -> ButtonDefaults.buttonColors()
                esCorrecta -> ButtonDefaults.buttonColors(
                    disabledContainerColor = Verde,
                    disabledContentColor = Color.White
                )
                esElegida -> ButtonDefaults.buttonColors(
                    disabledContainerColor = MaterialTheme.colorScheme.error,
                    disabledContentColor = MaterialTheme.colorScheme.onError
                )
                else -> ButtonDefaults.buttonColors()
            }
            Button(
                onClick = { onOpcionClick(opcion.numero) },
                enabled = elegida == null,
                colors = colores,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = opcion.nombre,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        if (elegida != null) {
            // El mote solo se revela al responder (acierto o fallo).
            Image(
                painter = painterResource(pregunta.correcta.imagen),
                contentDescription = stringResource(
                    R.string.play_mote_description,
                    pregunta.correcta.codigo,
                    pregunta.correcta.nombre
                ),
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
            Button(
                onClick = onSiguiente,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text(stringResource(R.string.play_next))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PlayScreenPreview() {
    CuponazoTrainerTheme {
        PlayScreen()
    }
}

@Preview(showBackground = true)
@Composable
private fun PlayContentRespondidaPreview() {
    CuponazoTrainerTheme {
        val pregunta = NumerosInMemoryRepository.generarPregunta(random = Random(1))
        PlayContent(
            pregunta = pregunta,
            elegida = pregunta.opciones.first { it != pregunta.correcta }.numero,
            aciertos = 3,
            respondidas = 5,
            onOpcionClick = {},
            onSiguiente = {}
        )
    }
}
