package net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.homescreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.cuponazotrainer.R
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.theme.CuponazoTrainerTheme

/**
 * Menú principal: tres botones, Study, Play y Stats.
 * No conoce la navegación; recibe los callbacks desde fuera.
 */
@Composable
fun HomeScreen(
    onStudyClick: () -> Unit,
    onPlayClick: () -> Unit,
    onStatsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineLarge
        )
        Button(
            onClick = onStudyClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.home_study))
        }
        Button(
            onClick = onPlayClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.home_play))
        }
        Button(
            onClick = onStatsClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.home_stats))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    CuponazoTrainerTheme {
        HomeScreen(onStudyClick = {}, onPlayClick = {}, onStatsClick = {})
    }
}
