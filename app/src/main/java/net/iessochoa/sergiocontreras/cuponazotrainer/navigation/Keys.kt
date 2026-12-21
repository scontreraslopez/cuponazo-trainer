package net.iessochoa.sergiocontreras.cuponazotrainer.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/** Menú principal con los botones Study y Play. */
@Serializable
data object Home : NavKey

/** Lista de terminaciones para estudiar. */
@Serializable
data object Study : NavKey

/** Pantalla de juego. */
@Serializable
data object Play : NavKey

/** Estadísticas de las partidas jugadas. */
@Serializable
data object Stats : NavKey
