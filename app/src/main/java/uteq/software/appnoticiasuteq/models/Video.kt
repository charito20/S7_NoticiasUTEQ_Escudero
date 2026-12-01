package uteq.software.appnoticiasuteq.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Modelo de la tabla "videos_youtube" de Supabase.
 * @SerialName indica el nombre EXACTO de la columna en la tabla.
 */
@Serializable
data class Video(
    @SerialName("id") val id: Long? = null,
    @SerialName("titulo") val titulo: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    @SerialName("url") val url: String? = null,                          // enlace de YouTube
    @SerialName("imagen") val imagen: String? = null                     // portada del video
)
