package uteq.software.appnoticiasuteq.utils

import android.content.Context
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import io.github.jan.supabase.exceptions.RestException

/** Muestra un diálogo Material con el error de la consulta a Supabase. */
object SupabaseErrorHandler {

    fun show(context: Context, e: Throwable) {
        val mensaje = when (e) {
            is RestException -> "Error en la consulta a Supabase:\n${e.message}"
            else -> "No se pudo conectar con el servidor. Revise su conexión a Internet.\n\n${e.message ?: ""}"
        }
        MaterialAlertDialogBuilder(context)
            .setTitle("Error")
            .setMessage(mensaje)
            .setPositiveButton("Aceptar", null)
            .show()
    }
}
