package net.iessochoa.sergiocontreras.cuponazotrainer.data

import android.content.Context

/**
 * Contenedor de dependencias de la app (inyección manual).
 * Es una interfaz para poder sustituirlo por uno falso en tests o previews.
 */
interface AppContainer {
    val numerosRepository: NumerosRepository
    val partidasRepository: PartidasRepository
}

/**
 * Implementación real. Se crea una sola vez, en
 * [net.iessochoa.sergiocontreras.cuponazotrainer.CuponazoTrainerApplication],
 * y vive tanto como el proceso: sobrevive a rotaciones y recreaciones de la Activity.
 *
 * Cuando llegue Room, la base de datos se construye aquí con [context]
 * (`Room.databaseBuilder(context, ...)`) y el repositorio de partidas la usa.
 */
class DefaultAppContainer(private val context: Context) : AppContainer {
    override val numerosRepository: NumerosRepository = NumerosInMemoryRepository
    override val partidasRepository: PartidasRepository = PartidasDummyRepository
}
