package net.iessochoa.sergiocontreras.cuponazotrainer

import android.app.Application
import net.iessochoa.sergiocontreras.cuponazotrainer.data.AppContainer
import net.iessochoa.sergiocontreras.cuponazotrainer.data.DefaultAppContainer

/**
 * Se crea una vez por proceso, antes que cualquier Activity.
 * Registrada en el manifest con `android:name=".CuponazoTrainerApplication"`.
 */
class CuponazoTrainerApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(applicationContext)
    }
}
