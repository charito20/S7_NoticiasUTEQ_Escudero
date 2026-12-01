package uteq.software.appnoticiasuteq.data

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import uteq.software.appnoticiasuteq.BuildConfig

/**
 * Cliente único de Supabase (patrón Singleton con "object").
 * La URL y la clave se leen de local.properties a través de BuildConfig.
 */
object SupabaseManager {
    val client = createSupabaseClient(
        supabaseUrl = BuildConfig.SUPABASE_URL,
        supabaseKey = BuildConfig.SUPABASE_KEY
    ) {
        install(Postgrest) // módulo para consultar tablas (select, order, limit...)
    }
}
