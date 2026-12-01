package uteq.software.appnoticiasuteq.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import uteq.software.appnoticiasuteq.R
import uteq.software.appnoticiasuteq.models.Noticia
import uteq.software.appnoticiasuteq.utils.EnlaceUtils

/**
 * Adaptador personalizado del ListView de noticias.
 * Infla item_noticia.xml por cada fila y llena sus vistas con los datos de una Noticia.
 */
class NoticiaAdapter(
    context: Context,
    private val noticias: List<Noticia>
) : ArrayAdapter<Noticia>(context, R.layout.item_noticia, noticias) {

    // Patrón ViewHolder: guarda las referencias para no repetir findViewById al hacer scroll
    private class ViewHolder(view: View) {
        val txtCategoria: TextView = view.findViewById(R.id.txtCategoria)
        val txtTitulo: TextView = view.findViewById(R.id.txtTitulo)
        val imgPortada: ImageView = view.findViewById(R.id.imgPortada)
        val txtFecha: TextView = view.findViewById(R.id.txtFecha)
        val txtEnlace: TextView = view.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_noticia, parent, false)
        val holder = view.tag as? ViewHolder ?: ViewHolder(view).also { view.tag = it }

        val noticia = noticias[position]

        holder.txtCategoria.text = noticia.categoria.orEmpty()
        holder.txtCategoria.setTextColor(colorCategoria(noticia.categoria))
        holder.txtTitulo.text = noticia.titulo.orEmpty()
        holder.txtFecha.text = "Publicada el: ${EnlaceUtils.formatearFecha(noticia.fechaPublicacion)}"
        holder.txtEnlace.text = noticia.url.orEmpty()

        // Glide descarga la imagen desde Internet y la coloca en el ImageView
        Glide.with(context)
            .load(noticia.imagen)
            .placeholder(R.drawable.bg_imagen_placeholder)
            .error(R.drawable.bg_imagen_placeholder)
            .centerCrop()
            .into(holder.imgPortada)

        // Al tocar el enlace se abre la noticia en el navegador (Intent)
        holder.txtEnlace.setOnClickListener { EnlaceUtils.abrirEnlace(context, noticia.url) }

        return view
    }

    // Cada categoría se muestra con un color distinto (como en el diseño de referencia)
    private fun colorCategoria(categoria: String?): Int {
        val c = categoria.orEmpty().lowercase()
        val color = when {
            c.contains("institucional") -> R.color.cat_institucional
            c.contains("acad") -> R.color.cat_academica
            c.contains("investig") -> R.color.cat_investigacion
            c.contains("social") || c.contains("cultural") -> R.color.cat_social
            else -> R.color.uteq_verde
        }
        return ContextCompat.getColor(context, color)
    }
}
