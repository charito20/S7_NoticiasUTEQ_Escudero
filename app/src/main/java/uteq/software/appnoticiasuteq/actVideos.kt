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
import uteq.software.appnoticiasuteq.adapters.VideoAdapter
import uteq.software.appnoticiasuteq.data.SupabaseManager
import uteq.software.appnoticiasuteq.models.Video
import uteq.software.appnoticiasuteq.utils.SupabaseErrorHandler

/**
 * Interfaz 2: últimos 10 videos de resúmenes semanales de la UTEQ
 * (tabla "videos_youtube"), ordenados por fecha de forma descendente.
 */
class actVideos : AppCompatActivity() {

    private lateinit var lvVideos: ListView
    private lateinit var progressVideos: ProgressBar
    private lateinit var txtVacio: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT))
        setContentView(R.layout.activity_act_videos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        lvVideos = findViewById(R.id.lvVideos)
        progressVideos = findViewById(R.id.progressVideos)
        txtVacio = findViewById(R.id.txtVacio)

        cargarVideos()
    }

    private fun cargarVideos() {
        lifecycleScope.launch {
            progressVideos.visibility = View.VISIBLE
            try {
                val videos = SupabaseManager.client.from("videos_youtube")
                    .select(Columns.list("id", "titulo", "fecha_publicacion", "url", "imagen")) {
                        order("fecha_publicacion", Order.DESCENDING) // más recientes primero
                        limit(10)
                    }
                    .decodeList<Video>()

                lvVideos.adapter = VideoAdapter(this@actVideos, videos)
                txtVacio.visibility = if (videos.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@actVideos, e)
            } finally {
                progressVideos.visibility = View.GONE
            }
        }
    }
}
