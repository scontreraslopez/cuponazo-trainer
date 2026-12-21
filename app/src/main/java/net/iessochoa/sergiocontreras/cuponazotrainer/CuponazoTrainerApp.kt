package net.iessochoa.sergiocontreras.cuponazotrainer

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iessochoa.sergiocontreras.cuponazotrainer.navigation.Home
import net.iessochoa.sergiocontreras.cuponazotrainer.navigation.Play
import net.iessochoa.sergiocontreras.cuponazotrainer.navigation.Stats
import net.iessochoa.sergiocontreras.cuponazotrainer.navigation.Study
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.HomeScreen
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.PlayScreen
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.StatsScreen
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.StudyScreenLazyGrid
import net.iessochoa.sergiocontreras.cuponazotrainer.ui.theme.CuponazoTrainerTheme

/**
 * Project: Cuponazo Trainer
 * From: net.iessochoa.sergiocontreras.cuponazotrainer
 * Created by: Contr
 * On: 23/10/2026 at 13:59
 * Creado en Settings -> Editor -> File and Code Templates
 */

@Composable
fun CuponazoTrainerApp() {
    CuponazoTrainerTheme {
        val backStack = rememberNavBackStack(Home)

        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            NavDisplay(
                backStack = backStack,
                onBack = { backStack.removeLastOrNull() },
                modifier = Modifier.padding(innerPadding),
                entryProvider = entryProvider {
                    entry<Home> {
                        HomeScreen(
                            onStudyClick = { backStack.add(Study) },
                            onPlayClick = { backStack.add(Play) },
                            onStatsClick = { backStack.add(Stats) }
                        )
                    }
                    entry<Study> { StudyScreenLazyGrid() }
                    entry<Play> { PlayScreen() }
                    entry<Stats> { StatsScreen() }
                }
            )
        }
    }
}
