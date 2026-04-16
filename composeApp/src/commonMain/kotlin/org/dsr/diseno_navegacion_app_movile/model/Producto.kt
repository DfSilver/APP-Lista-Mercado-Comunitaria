package org.dsr.diseno_navegacion_app_movile.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Producto(
    @SerialName("id_producto") val idProducto: Int = 0,
    val nombre: String,
    val cantidad: Int = 1,
    val comprado: Int = 0,
    @SerialName("id_lista") val idLista: Int
)

@Serializable
data class RespuestaLogin(
    val ok: Boolean,
    @SerialName("id_usuario") val idUsuario: Int? = null,
    val nombre: String? = null,
    val correo: String? = null,
    @SerialName("id_lista") val idLista: Int? = null,
    val error: String? = null
)

@Serializable
data class RespuestaGeneral(
    val ok: Boolean? = null,
    val error: String? = null,
    @SerialName("id_producto") val idProducto: Int? = null,
    @SerialName("id_usuario") val idUsuario: Int? = null,
    val nombre: String? = null
)

@Serializable
data class Companero(
    @SerialName("id_usuario") val idUsuario: Int,
    @SerialName("nombre_display") val nombre: String,
    val correo: String
)

// ✅ NUEVO: clase serializable para editar usuario
// Reemplaza el buildMap<String, Any> que Ktor no puede serializar
@Serializable
data class EditarUsuarioRequest(
    @SerialName("id_usuario") val idUsuario: Int,
    @SerialName("nombre_display") val nombreDisplay: String,
    @SerialName("contrasena_actual") val contrasenaActual: String,
    @SerialName("nueva_contrasena") val nuevaContrasena: String? = null
)