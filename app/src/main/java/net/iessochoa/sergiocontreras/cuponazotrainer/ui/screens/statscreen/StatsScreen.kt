package net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.statscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import net.iessochoa.sergiocontreras.cuponazotrainer.R
import net.iessochoa.sergiocontreras.cuponazotrainer.model.Partida
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.theme.CuponazoTrainerTheme
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

// Pesos de las columnas, compartidos por cabecera y filas para que queden alineadas.
private const val PESO_FECHA = 2.4f
private const val PESO_NUMERO = 1f

private val FORMATO_FECHA: DateTimeFormatter =
    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

private fun formatearFecha(millis: Long): String =
    FORMATO_FECHA.format(Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault()))

/**
 * Tabla de partidas: fecha/hora de inicio, aciertos, fallos y % de acierto.
 * La cabecera queda fija y las filas van en un [LazyColumn].
 */
@Composable
fun StatsScreen(
    modifier: Modifier = Modifier,
    viewModel: StatsScreenViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    StatsContent(uiState = uiState, modifier = modifier)
}

@Composable
private fun StatsContent(
    uiState: StatsScreenUiState,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        stickyHeader {
            Surface(color = MaterialTheme.colorScheme.background) {
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    CeldaCabecera(stringResource(R.string.stats_fecha), PESO_FECHA, TextAlign.Start)
                    CeldaCabecera(stringResource(R.string.stats_aciertos), PESO_NUMERO)
                    CeldaCabecera(stringResource(R.string.stats_fallos), PESO_NUMERO)
                    CeldaCabecera(stringResource(R.string.stats_porcentaje), PESO_NUMERO)
                }
            }
            HorizontalDivider()
        }

        items(uiState.partidas, key = { it.id }) { partida ->
            FilaPartida(partida)
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
}

@Composable
private fun FilaPartida(partida: Partida, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        Text(
            text = formatearFecha(partida.fechaInicio),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(PESO_FECHA)
        )
        Celda(partida.aciertos.toString(), PESO_NUMERO)
        Celda(partida.fallos.toString(), PESO_NUMERO)
        Celda("${partida.porcentaje}%", PESO_NUMERO)
    }
}

@Composable
private fun RowScope.CeldaCabecera(
    texto: String,
    peso: Float,
    align: TextAlign = TextAlign.Center
) {
    Text(
        text = texto,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        textAlign = align,
        modifier = Modifier.weight(peso)
    )
}

@Composable
private fun RowScope.Celda(texto: String, peso: Float) {
    Text(
        text = texto,
        style = MaterialTheme.typography.bodyMedium,
        textAlign = TextAlign.Center,
        modifier = Modifier.weight(peso)
    )
}

@Preview(showBackground = true)
@Composable
private fun StatsContentPreview() {
    CuponazoTrainerTheme {
        StatsContent(
            uiState = StatsScreenUiState(
                partidas = listOf(
                    Partida(2, 1_766_000_000_000, aciertos = 9, fallos = 1),
                    Partida(1, 1_765_000_000_000, aciertos = 4, fallos = 6),
                )
            )
        )
    }
}
