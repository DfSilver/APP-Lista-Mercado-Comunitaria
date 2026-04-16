package org.dsr.diseno_navegacion_app_movile.model

import kotlinx.serialization.Serializable

@Serializable
data class CompaneroProductoDto(
    val id_usuario: Int,
    val nombre_display: String,
    val correo: String,
    val id_producto: Int? = null,
    val nombre: String? = null,
    val cantidad: Int? = null
)