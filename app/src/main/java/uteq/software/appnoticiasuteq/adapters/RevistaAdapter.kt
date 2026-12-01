package uteq.software.appnoticiasuteq.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import uteq.software.appnoticiasuteq.R
import uteq.software.appnoticiasuteq.models.Revista
import uteq.software.appnoticiasuteq.utils.EnlaceUtils

/**
 * Adaptador personalizado del ListView de revistas mensuales.
 * Infla item_revista.xml: portada a la izquierda e información a la derecha.
 */
class RevistaAdapter(
    context: Context,
    private val revistas: List<Revista>
) : ArrayAdapter<Revista>(context, R.layout.item_revista, revistas) {

    private class ViewHolder(view: View) {
        val imgPortada: ImageView = view.findViewById(R.id.imgPortada)
        val txtTitulo: TextView = view.findViewById(R.id.txtTitulo)
        val txtFecha: TextView = view.findViewById(R.id.txtFecha)
        val txtEnlace: TextView = view.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_revista, parent, false)
        val holder = view.tag as? ViewHolder ?: ViewHolder(view).also { view.tag = it }

        val revista = revistas[position]

        holder.txtTitulo.text = revista.titulo ?: "Revista Mensual UTEQ"
        holder.txtFecha.text = "Año: ${revista.anio ?: "-"} Mes ${revista.mes ?: "-"}"
        holder.txtEnlace.text = revista.url.orEmpty()

        Glide.with(context)
            .load(revista.imagen)
            .placeholder(R.drawable.bg_imagen_placeholder)
            .error(R.drawable.bg_imagen_placeholder)
            .fitCenter()
            .into(holder.imgPortada)

        // Al tocar el enlace se abre el PDF de la revista en el navegador
        holder.txtEnlace.setOnClickListener { EnlaceUtils.abrirEnlace(context, revista.url) }

        return view
    }
}
