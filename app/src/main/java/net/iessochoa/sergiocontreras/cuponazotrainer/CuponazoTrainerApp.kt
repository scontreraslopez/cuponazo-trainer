package net.iessochoa.sergiocontreras.cuponazotrainer

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.entryProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import net.iessochoa.sergiocontreras.cuponazotrainer.data.NumerosInMemoryRepository
import net.iessochoa.sergiocontreras.cuponazotrainer.data.NumerosRepository
import net.iessochoa.sergiocontreras.cuponazotrainer.data.PartidasDummyRepository
import net.iessochoa.sergiocontreras.cuponazotrainer.data.PartidasRepository
import net.iessochoa.sergiocontreras.cuponazotrainer.navigation.Home
import net.iessochoa.sergiocontreras.cuponazotrainer.navigation.Play
import net.iessochoa.sergiocontreras.cuponazotrainer.navigation.Stats
import net.iessochoa.sergiocontreras.cuponazotrainer.navigation.Study
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.components.BackButton
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.homescreen.HomeScreen
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.playscreen.PlayScreen
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.playscreen.PlayScreenViewModel
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.statscreen.StatsScreen
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.statscreen.StatsScreenViewModel
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.studyscreen.StudyScreenLazyGrid
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.theme.CuponazoTrainerTheme

/**
 * Project: Cuponazo Trainer
 * From: net.iessochoa.sergiocontreras.cuponazotrainer
 * Created by: Contr
 * On: 23/10/2026 at 13:59
 * Creado en Settings -> Editor -> File and Code Templates
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CuponazoTrainerApp() {
    // Raíz de composición: aquí se eligen las implementaciones concretas.
    val numerosRepository: NumerosRepository = NumerosInMemoryRepository
    val partidasRepository: PartidasRepository = PartidasDummyRepository
    val allTerminaciones = numerosRepository.TERMINACIONES
    CuponazoTrainerTheme {
        val backStack = rememberNavBackStack(Home)

        // Pantalla actual: la última del back stack (Home si se vació).
        val currentKey = backStack.lastOrNull() ?: Home

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(titleFor(currentKey))) },
                    navigationIcon = {
                        // Flecha de volver en todas las pantallas menos en Home.
                        if (currentKey != Home) {
                            BackButton(onClick = { backStack.removeLastOrNull() })
                        }
                    }
                )
            }
        ) { innerPadding ->
            NavDisplay(
                backStack = backStack,
                onBack = { backStack.removeLastOrNull() },
                modifier = Modifier.padding(innerPadding),
                // El ViewModel de cada pantalla se destruye al sacarla de la pila.
                entryDecorators = listOf(
                    rememberSaveableStateHolderNavEntryDecorator(),
                    rememberViewModelStoreNavEntryDecorator()
                ),
                entryProvider = entryProvider {
                    entry<Home> {
                        HomeScreen(
                            onStudyClick = { backStack.add(Study) },
                            onPlayClick = { backStack.add(Play) },
                            onStatsClick = { backStack.add(Stats) }
                        )
                    }
                    entry<Study> {
                        StudyScreenLazyGrid(allTerminaciones = allTerminaciones)
                    }
                    entry<Play> {
                        PlayScreen(
                            viewModel = viewModel(
                                factory = PlayScreenViewModel.factory(numerosRepository)
                            )
                        )
                    }
                    entry<Stats> {
                        StatsScreen(
                            viewModel = viewModel(
                                factory = StatsScreenViewModel.factory(partidasRepository)
                            )
                        )
                    }
                }
            )
        }
    }
}

@StringRes
private fun titleFor(key: Any): Int = when (key) {
    Study -> R.string.study_title
    Play -> R.string.play_title
    Stats -> R.string.stats_title
    else -> R.string.app_name // Home
}
