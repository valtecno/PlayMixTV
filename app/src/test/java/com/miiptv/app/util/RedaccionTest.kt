package com.miiptv.app.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class RedaccionTest {

    @Test
    fun `quita usuario y clave de la ruta de stream`() {
        val entrada = "https://panel.example/live/juan123/Secreta99/45.ts"
        assertEquals("https://panel.example/live/<usuario>/<clave>/45.ts", Redaccion.limpiar(entrada))
    }

    @Test
    fun `quita usuario y clave de la consulta de la API`() {
        val entrada = "https://panel.example/player_api.php?username=juan123&password=Secreta99&action=get_vod_streams"
        val salida = Redaccion.limpiar(entrada)
        assertEquals("https://panel.example/player_api.php?username=<oculto>&password=<oculto>&action=get_vod_streams", salida)
        assertFalse(salida.contains("Secreta99"))
    }

    @Test
    fun `no toca texto sin credenciales`() {
        val entrada = "IllegalStateException: sin red en Hilo main"
        assertEquals(entrada, Redaccion.limpiar(entrada))
    }
}
