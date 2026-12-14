package com.miiptv.app.util

/**
 * Quita las credenciales de un texto antes de guardarlo o mostrarlo (registro
 * de cierres, informe de diagnóstico). Las URLs de Xtream llevan usuario y
 * clave en la ruta (/live/USUARIO/CLAVE/id.ts) o en la consulta
 * (player_api.php?username=&password=); ambas formas se reemplazan.
 */
object Redaccion {

    private val rutaXtream = Regex("(/(?:live|movie|series|timeshift)/)[^/\\s]+/[^/\\s]+")
    private val consulta = Regex("(?i)\\b(username|password|pass|user|token)=[^&\\s]+")

    fun limpiar(texto: String): String {
        val sinRuta = rutaXtream.replace(texto) { m ->
            m.groupValues[1] + "<usuario>/<clave>"
        }
        return consulta.replace(sinRuta) { m ->
            m.value.substringBefore('=') + "=<oculto>"
        }
    }
}
