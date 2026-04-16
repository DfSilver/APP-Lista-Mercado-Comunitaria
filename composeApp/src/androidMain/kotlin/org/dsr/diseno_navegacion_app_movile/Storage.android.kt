package org.dsr.diseno_navegacion_app_movile

import android.content.Context
import android.content.SharedPreferences

actual object Storage {
    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.getSharedPreferences("go8hop_prefs", Context.MODE_PRIVATE)
    }

    actual fun guardarString(clave: String, valor: String) {
        prefs.edit().putString(clave, valor).apply()
    }

    actual fun obtenerString(clave: String, porDefecto: String): String {
        return prefs.getString(clave, porDefecto) ?: porDefecto
    }

    actual fun guardarBoolean(clave: String, valor: Boolean) {
        prefs.edit().putBoolean(clave, valor).apply()
    }

    actual fun obtenerBoolean(clave: String, porDefecto: Boolean): Boolean {
        return prefs.getBoolean(clave, porDefecto)
    }
}
