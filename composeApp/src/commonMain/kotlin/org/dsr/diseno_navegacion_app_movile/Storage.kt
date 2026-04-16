package org.dsr.diseno_navegacion_app_movile

expect object Storage {
    fun guardarString(clave: String, valor: String)
    fun obtenerString(clave: String, porDefecto: String = ""): String
    fun guardarBoolean(clave: String, valor: Boolean)
    fun obtenerBoolean(clave: String, porDefecto: Boolean = false): Boolean
}
