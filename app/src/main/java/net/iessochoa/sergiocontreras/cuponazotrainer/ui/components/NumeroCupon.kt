package net.iessochoa.sergiocontreras.cuponazotrainer.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.theme.CuponazoTrainerTheme

/**
 * Número del cupón de 5 cifras (000XX) con una bola ovalada por cifra,
 * al estilo del cupón: óvalo gris con el dígito en blanco y "ONCE" arriba
 * (boca abajo) y abajo.
 *
 * @param codigo terminación de 2 cifras ("07"); se antepone "000".
 */
@Composable
fun NumeroCupon(
    codigo: String,
    modifier: Modifier = Modifier
) {
    val digitos = "000$codigo"
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally)
    ) {
        digitos.forEach { digito ->
            BolaDigito(digito = digito, modifier = Modifier.weight(1f, fill = false))
        }
    }
}

@Composable
private fun BolaDigito(
    digito: Char,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier
            .aspectRatio(0.6f)
            .clip(RoundedCornerShape(percent = 50))
            .background(Brush.verticalGradient(listOf(Color(0xFF8A8A8A), Color(0xFF4A4A4A))))
            .border(BorderStroke(2.dp, Color(0xFFDDDDDD)), RoundedCornerShape(percent = 50)),
        contentAlignment = Alignment.Center
    ) {
        // Tamaños en función del ancho de la bola, para que escale con la pantalla.
        val ancho = maxWidth
        val density = LocalDensity.current
        val sp = { fraccion: Float -> with(density) { (ancho * fraccion).toSp() } }

        Text(
            text = "ONCE",
            color = Color.White,
            fontSize = sp(0.17f),
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = ancho * 0.22f)
                .rotate(180f)
        )
        Text(
            text = digito.toString(),
            color = Color.White,
            fontSize = sp(0.8f),
            fontWeight = FontWeight.Black,
            style = androidx.compose.ui.text.TextStyle(fontFeatureSettings = "tnum")
        )
        Text(
            text = "ONCE",
            color = Color.White,
            fontSize = sp(0.17f),
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = ancho * 0.22f)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun NumeroCuponPreview() {
    CuponazoTrainerTheme {
        NumeroCupon(codigo = "07", modifier = Modifier.padding(16.dp))
    }
}
