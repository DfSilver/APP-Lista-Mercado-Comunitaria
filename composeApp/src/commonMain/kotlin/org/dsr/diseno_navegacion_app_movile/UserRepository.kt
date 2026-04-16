package org.dsr.diseno_navegacion_app_movile



object UserRepository {

    private val usuariosPorDefecto = mapOf(
        "isabella" to "1234",
        "daniel" to "12345",
        "yamil" to "123456"
    )

    private val usuarios = mutableMapOf<String, String>()

    // Carga usuarios guardados + defaults
    fun init() {
        val guardados = Storage.obtenerString("usuarios", "")
        if (guardados.isBlank()) {
            usuarios.putAll(usuariosPorDefecto)
            guardarTodos()
        } else {
            val pares = guardados.split("|")
            for (par in pares) {
                val partes = par.split(":")
                if (partes.size == 2) {
                    usuarios[partes[0]] = partes[1]
                }
            }
            // Asegura que los defaults siempre existan
            usuariosPorDefecto.forEach { (k, v) ->
                if (!usuarios.containsKey(k)) usuarios[k] = v
            }
            guardarTodos()
        }
    }

    private fun guardarTodos() {
        val serializado = usuarios.entries.joinToString("|") { "${it.key}:${it.value}" }
        Storage.guardarString("usuarios", serializado)
    }

    fun validarLogin(usuario: String, contrasena: String): Boolean {
        return usuarios[usuario.lowercase().trim()] == contrasena.trim()
    }

    fun registrarUsuario(usuario: String, contrasena: String): Boolean {
        val key = usuario.lowercase().trim()
        if (key.isBlank() || contrasena.isBlank()) return false
        if (usuarios.containsKey(key)) return false
        usuarios[key] = contrasena.trim()
        guardarTodos()
        return true
    }

    fun existeUsuario(usuario: String): Boolean {
        return usuarios.containsKey(usuario.lowercase().trim())
    }

    fun editarUsuario(
        usuarioActual: String,
        nuevoUsuario: String,
        nuevaContrasena: String?
    ): Boolean {
        val keyActual = usuarioActual.lowercase().trim()
        val keyNuevo = nuevoUsuario.lowercase().trim()
        if (keyNuevo.isBlank()) return false
        if (keyActual != keyNuevo && usuarios.containsKey(keyNuevo)) return false
        val contrasenaActual = usuarios[keyActual] ?: return false
        usuarios.remove(keyActual)
        usuarios[keyNuevo] = nuevaContrasena?.trim()?.ifBlank { null } ?: contrasenaActual
        guardarTodos()
        return true
    }

    fun eliminarUsuario(usuario: String) {
        usuarios.remove(usuario.lowercase().trim())
        guardarTodos()
    }
}
