package uteq.software.appnoticiasuteq.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri

/**
 * Abre enlaces externos (noticias, videos de YouTube, revistas PDF)
 * mediante un Intent implícito ACTION_VIEW.
 * Android decide qué app lo abre: el navegador o la app de YouTube.
 */
object EnlaceUtils {

    fun abrirEnlace(context: Context, url: String?) {
        if (url.isNullOrBlank()) {
            Toast.makeText(context, "Este registro no tiene enlace", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(Intent.ACTION_VIEW, url.trim().toUri())
        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, "No hay una aplicación para abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }

    /** Muestra solo la parte de fecha (yyyy-MM-dd) aunque la columna sea timestamp. */
    fun formatearFecha(fecha: String?): String = fecha?.take(10) ?: "Sin fecha"
}
