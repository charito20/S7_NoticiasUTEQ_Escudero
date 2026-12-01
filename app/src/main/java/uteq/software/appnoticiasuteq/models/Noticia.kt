package uteq.software.appnoticiasuteq.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Modelo de la tabla "noticias" de Supabase.
 * @SerialName indica el nombre EXACTO de la columna en la tabla.
 */
@Serializable
data class Noticia(
    @SerialName("id") val id: Long? = null,
    @SerialName("titulo") val titulo: String? = null,                    // titular de la noticia
    @SerialName("categoria") val categoria: String? = null,              // Institucional, Académica...
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    @SerialName("url") val url: String? = null,                          // enlace a la noticia completa
    @SerialName("imagen") val imagen: String? = null                     // URL de la imagen de portada
)
