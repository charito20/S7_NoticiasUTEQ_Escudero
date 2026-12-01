package uteq.software.appnoticiasuteq

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Pantalla principal (LAUNCHER): menú para ir a las tres interfaces
 * Noticias, Videos de resúmenes semanales y Revistas mensuales.
 */
class actMenuPrincipal : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Fondo blanco: íconos oscuros en la barra de estado
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT))
        setContentView(R.layout.activity_act_menu_principal)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Navegación entre pantallas con Intent explícito
        findViewById<View>(R.id.cardNoticias).setOnClickListener {
            startActivity(Intent(this, actNoticias::class.java))
        }
        findViewById<View>(R.id.cardVideos).setOnClickListener {
            startActivity(Intent(this, actVideos::class.java))
        }
        findViewById<View>(R.id.cardRevistas).setOnClickListener {
            startActivity(Intent(this, actRevistas::class.java))
        }
    }
}
