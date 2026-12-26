package io.github.nerushkolya.locator

import java.util.Properties
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class MapRenderingTest {
    private val properties = Properties()
    private val limit = "org.bytedeco.javacpp.maxPhysicalBytes"

    private fun configure(
        internalDebug: Boolean = true,
        sdk: Int = 29,
        hardware: String = "ranchu",
        heapMiB: Long = 16,
    ) = prepareMapRendering(internalDebug, sdk, hardware, heapMiB * 1024 * 1024, properties)

    @Test
    fun `API 29 emulator uses a texture and a bounded process limit on a small heap`() {
        assertTrue(configure())
        assertEquals("256M", properties.getProperty(limit))
    }

    @Test
    fun `phones newer emulators and distribution builds keep the defaults`() {
        assertFalse(configure(hardware = "qcom"))
        assertFalse(configure(sdk = 37))
        assertFalse(configure(internalDebug = false))
        assertTrue(properties.isEmpty())
    }

    @Test
    fun `texture does not require changing a sufficient or explicit limit`() {
        assertTrue(configure(heapMiB = 576))
        assertTrue(properties.isEmpty())
        properties.setProperty(limit, "128M")
        assertTrue(configure())
        assertEquals("128M", properties.getProperty(limit))
    }
}
