package com.miiptv.app.util

import org.junit.Assert.assertEquals
import org.junit.Test

class DataSyncKeyTest {

    @Test
    fun `mismo nombre de perfil da la misma clave en cualquier equipo`() {
        assertEquals("juan", slugPerfil("Juan"))
        assertEquals("juan", slugPerfil("  juan  "))
        assertEquals("juan", slugPerfil("JUAN"))
    }

    @Test
    fun `espacios y simbolos se convierten en guion bajo sin repetirse`() {
        assertEquals("perfil_1", slugPerfil("Perfil 1"))
        assertEquals("mama_papa", slugPerfil("Mamá & Papá"))
        assertEquals("maria", slugPerfil("María"))
    }

    @Test
    fun `nombre vacio o solo simbolos usa perfil como respaldo`() {
        assertEquals("perfil", slugPerfil("   "))
        assertEquals("perfil", slugPerfil("***"))
    }

    @Test
    fun `nombre largo se corta a 40 caracteres`() {
        assertEquals(40, slugPerfil("a".repeat(80)).length)
    }
}
