package io.github.nerushkolya.locator

import java.util.Properties

/** Configure JavaCPP before the first map is created and return whether it needs a texture. */
internal fun prepareMapRendering(
    internalDebug: Boolean,
    sdk: Int,
    hardware: String,
    heapBytes: Long = Runtime.getRuntime().maxMemory(),
    properties: Properties = System.getProperties(),
): Boolean {
    if (!internalDebug || sdk != 29 || hardware != "ranchu") return false

    // On some API 29 boots ART reports a 16 MiB heap. JavaCPP's default process
    // limit (4 x heap) then rejects the renderer before it can draw the first frame.
    val limit = "org.bytedeco.javacpp.maxPhysicalBytes"
    if (heapBytes < 64L * 1024 * 1024 && properties.getProperty(limit.lowercase()) == null) {
        properties.putIfAbsent(limit, "256M")
    }
    // SurfaceView leaves the status header black on this emulator.
    return true
}
