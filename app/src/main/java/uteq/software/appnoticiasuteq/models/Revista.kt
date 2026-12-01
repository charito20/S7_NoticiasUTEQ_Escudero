package uteq.software.appnoticiasuteq.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Modelo de la tabla "revistas" de Supabase.
 * @SerialName indica el nombre EXACTO de la columna en la tabla.
 */
@Serializable
data class Revista(
    @SerialName("id") val id: Long? = null,
    @SerialName("titulo") val titulo: String? = null,
    @SerialName("anio") val anio: Int? = null,      // año de publicación
    @SerialName("mes") val mes: Int? = null,        // mes de publicación (1-12)
    @SerialName("url") val url: String? = null,     // enlace al PDF de la edición
    @SerialName("imagen") val imagen: String? = null // portada de la revista
)
