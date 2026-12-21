package net.iessochoa.sergiocontreras.cuponazotrainer.data

import net.iessochoa.sergiocontreras.cuponazotrainer.model.Partida

/**
 * Origen de las partidas. Hoy lo implementa [PartidasDummyRepository];
 * cuando llegue Room bastará con otra implementación (el DAO puede devolver
 * Flow<List<Partida>> y adaptarse aquí).
 */
interface PartidasRepository {
    fun getPartidas(): List<Partida>
}
