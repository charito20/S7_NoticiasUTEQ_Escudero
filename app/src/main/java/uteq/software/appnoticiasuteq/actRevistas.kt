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
import uteq.software.appnoticiasuteq.adapters.RevistaAdapter
import uteq.software.appnoticiasuteq.data.SupabaseManager
import uteq.software.appnoticiasuteq.models.Revista
import uteq.software.appnoticiasuteq.utils.SupabaseErrorHandler

/**
 * Interfaz 3: últimas 10 ediciones de la Revista Mensual UTEQ
 * (tabla "revistas"), ordenadas por año y mes de forma descendente.
 */
class actRevistas : AppCompatActivity() {

    private lateinit var lvRevistas: ListView
    private lateinit var progressRevistas: ProgressBar
    private lateinit var txtVacio: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT))
        setContentView(R.layout.activity_act_revistas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        lvRevistas = findViewById(R.id.lvRevistas)
        progressRevistas = findViewById(R.id.progressRevistas)
        txtVacio = findViewById(R.id.txtVacio)

        cargarRevistas()
    }

    private fun cargarRevistas() {
        lifecycleScope.launch {
            progressRevistas.visibility = View.VISIBLE
            try {
                val revistas = SupabaseManager.client.from("revistas")
                    .select(Columns.list("id", "titulo", "anio", "mes", "url", "imagen")) {
                        order("anio", Order.DESCENDING) // primero por año
                        order("mes", Order.DESCENDING)  // luego por mes
                        limit(10)
                    }
                    .decodeList<Revista>()

                lvRevistas.adapter = RevistaAdapter(this@actRevistas, revistas)
                txtVacio.visibility = if (revistas.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@actRevistas, e)
            } finally {
                progressRevistas.visibility = View.GONE
            }
        }
    }
}
