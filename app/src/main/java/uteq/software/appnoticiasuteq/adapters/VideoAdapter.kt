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
import uteq.software.appnoticiasuteq.models.Video
import uteq.software.appnoticiasuteq.utils.EnlaceUtils

/**
 * Adaptador personalizado del ListView de videos de resúmenes semanales.
 * Infla item_video.xml por cada fila.
 */
class VideoAdapter(
    context: Context,
    private val videos: List<Video>
) : ArrayAdapter<Video>(context, R.layout.item_video, videos) {

    private class ViewHolder(view: View) {
        val txtTitulo: TextView = view.findViewById(R.id.txtTitulo)
        val imgPortada: ImageView = view.findViewById(R.id.imgPortada)
        val txtFecha: TextView = view.findViewById(R.id.txtFecha)
        val txtEnlace: TextView = view.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_video, parent, false)
        val holder = view.tag as? ViewHolder ?: ViewHolder(view).also { view.tag = it }

        val video = videos[position]

        holder.txtTitulo.text = video.titulo.orEmpty()
        holder.txtFecha.text = "Publicado el: ${EnlaceUtils.formatearFecha(video.fechaPublicacion)}"
        holder.txtEnlace.text = video.url.orEmpty()

        Glide.with(context)
            .load(video.imagen)
            .placeholder(R.drawable.bg_imagen_placeholder)
            .error(R.drawable.bg_imagen_placeholder)
            .centerCrop()
            .into(holder.imgPortada)

        // Tocar la portada o el enlace abre el video en YouTube o en el navegador
        val abrirVideo = View.OnClickListener { EnlaceUtils.abrirEnlace(context, video.url) }
        holder.imgPortada.setOnClickListener(abrirVideo)
        holder.txtEnlace.setOnClickListener(abrirVideo)

        return view
    }
}
