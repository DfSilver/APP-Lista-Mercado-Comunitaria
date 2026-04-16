package org.dsr.diseno_navegacion_app_movile

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform