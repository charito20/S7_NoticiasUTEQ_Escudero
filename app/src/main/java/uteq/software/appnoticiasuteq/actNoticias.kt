package uteq.software.appnoticiasuteq

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import uteq.software.appnoticiasuteq.adapters.NoticiaAdapter
import uteq.software.appnoticiasuteq.data.SupabaseManager
import uteq.software.appnoticiasuteq.models.Noticia
import uteq.software.appnoticiasuteq.utils.SupabaseErrorHandler

/**
 * Interfaz 1: últimas 10 noticias institucionales de la UTEQ
 * (tabla "noticias"), ordenadas por fecha de forma descendente.
 */
class actNoticias : AppCompatActivity() {

    private lateinit var lvNoticias: ListView
    private lateinit var progressNoticias: ProgressBar
    private lateinit var txtVacio: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT))
        setContentView(R.layout.activity_act_noticias)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        lvNoticias = findViewById(R.id.lvNoticias)
        progressNoticias = findViewById(R.id.progressNoticias)
        txtVacio = findViewById(R.id.txtVacio)

        cargarNoticias()
    }

    private fun cargarNoticias() {
        // Corrutina: la consulta a Supabase se hace sin bloquear la interfaz
        lifecycleScope.launch {
            progressNoticias.visibility = View.VISIBLE
            try {
                val noticias = SupabaseManager.client.from("noticias")
                    .select(Columns.list("id", "titulo", "categoria", "fecha_publicacion", "url", "imagen")) {
                        order("fecha_publicacion", Order.DESCENDING) // más recientes primero
                        limit(10)                         // solo las últimas 10
                    }
                    .decodeList<Noticia>()

                lvNoticias.adapter = NoticiaAdapter(this@actNoticias, noticias)
                txtVacio.visibility = if (noticias.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@actNoticias, e)
            } finally {
                progressNoticias.visibility = View.GONE
            }
        }
    }
}
