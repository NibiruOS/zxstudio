package zx.studio.core.memory

import zx.studio.core.file.toZ80V3
import java.io.File
import java.util.concurrent.TimeUnit
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Snapshot.debugInFuse(breakpoints: Set<UShort>) {
    val fileContent = toZ80V3(true)
    val tempDir = System.getProperty("java.io.tmpdir")
    val file = File(tempDir, "${Uuid.random()}.z80")

    file.writeBytes(ByteArray(fileContent.size) {
        fileContent[it].toByte()
    })

    Runtime.getRuntime().exec(
        arrayOf(
            "fuse",
            "--debugger-command",
            breakpoints.joinToString("\n") { "breakpoint $it" },
            "--graphics-filter",
            "4x",
            file.absolutePath
        )
    ).waitFor(30, TimeUnit.SECONDS) // Wait some seconds so it can load the TMP file before it gets deleted

    file.delete()
}