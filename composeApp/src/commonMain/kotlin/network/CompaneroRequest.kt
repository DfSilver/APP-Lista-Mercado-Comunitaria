package org.dsr.diseno_navegacion_app_movile.model

import kotlinx.serialization.Serializable

@Serializable
data class CompaneroRequest(
    val id_lista: Int,
    val correo: String
)