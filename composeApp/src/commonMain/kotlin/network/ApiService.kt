package network

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.dsr.diseno_navegacion_app_movile.model.*

const val BASE_URL = "http://10.0.2.2/coshop"

val httpClient = HttpClient {
    install(ContentNegotiation) {
        json(
            Json {
                ignoreUnknownKeys = true
                isLenient = true
            }
        )
    }
}

/* ================= USUARIOS ================= */

suspend fun apiRegistrar(
    correo: String,
    nombre: String,
    contrasena: String
): RespuestaLogin {
    return httpClient.post("$BASE_URL/usuarios.php?action=registro") {
        contentType(ContentType.Application.Json)
        setBody(
            mapOf(
                "correo" to correo,
                "nombre_display" to nombre,
                "contrasena" to contrasena
            )
        )
    }.body()
}

suspend fun apiLogin(
    correo: String,
    contrasena: String
): RespuestaLogin {
    return httpClient.post("$BASE_URL/usuarios.php?action=login") {
        contentType(ContentType.Application.Json)
        setBody(
            mapOf(
                "correo" to correo,
                "contrasena" to contrasena
            )
        )
    }.body()
}

suspend fun apiEditarUsuario(
    idUsuario: Int,
    nuevoNombre: String,
    contrasenaActual: String,
    nuevaContrasena: String?
): RespuestaGeneral {
    return httpClient.put("$BASE_URL/usuarios.php?action=editar") {
        contentType(ContentType.Application.Json)
        setBody(
            EditarUsuarioRequest(
                idUsuario = idUsuario,
                nombreDisplay = nuevoNombre,
                contrasenaActual = contrasenaActual,
                nuevaContrasena = nuevaContrasena
            )
        )
    }.body()
}

suspend fun apiEliminarUsuario(idUsuario: Int): RespuestaGeneral {
    return httpClient.delete("$BASE_URL/usuarios.php?action=eliminar&id_usuario=$idUsuario")
        .body()
}

/* ================= PRODUCTOS ================= */

suspend fun apiListarProductos(idLista: Int): List<Producto> {
    return try {
        httpClient.get("$BASE_URL/productos.php?id_lista=$idLista").body()
    } catch (e: Exception) {
        emptyList()
    }
}

suspend fun apiAgregarProducto(
    nombre: String,
    cantidad: Int,
    idLista: Int
): RespuestaGeneral {
    return httpClient.post("$BASE_URL/productos.php") {
        contentType(ContentType.Application.Json)
        setBody(
            Producto(
                nombre = nombre,
                cantidad = cantidad,
                idLista = idLista
            )
        )
    }.body()
}

suspend fun apiActualizarProducto(
    idProducto: Int,
    cantidad: Int
): RespuestaGeneral {
    return httpClient.put("$BASE_URL/productos.php?id_producto=$idProducto") {
        contentType(ContentType.Application.Json)
        setBody(mapOf("cantidad" to cantidad))
    }.body()
}

suspend fun apiEliminarProducto(idProducto: Int): RespuestaGeneral {
    return httpClient.delete("$BASE_URL/productos.php?id_producto=$idProducto")
        .body()
}

/* ================= COMPAÑEROS ================= */

suspend fun apiListarCompaneros(idLista: Int): List<Companero> {
    return try {
        httpClient.get("$BASE_URL/companeros.php?id_lista=$idLista").body()
    } catch (e: Exception) {
        emptyList()
    }
}

suspend fun apiAgregarCompanero(
    idLista: Int,
    correo: String
): RespuestaGeneral {
    return httpClient.post("$BASE_URL/companeros.php") {
        contentType(ContentType.Application.Json)
        setBody(
            CompaneroRequest(
                id_lista = idLista,
                correo = correo
            )
        )
    }.body()
}

suspend fun apiEliminarCompanero(
    idLista: Int,
    idUsuario: Int
): RespuestaGeneral {
    return httpClient.delete("$BASE_URL/companeros.php?id_lista=$idLista&id_usuario=$idUsuario")
        .body()
}