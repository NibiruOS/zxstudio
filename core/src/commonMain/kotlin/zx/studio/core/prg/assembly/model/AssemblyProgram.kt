package zx.studio.core.prg.assembly.model

import zx.studio.core.memory.Snapshot
import zx.studio.core.prg.common.model.Program

class AssemblyProgram(
    private val blocks: List<AssemblyBlock>,
    val breakpoints: Set<UShort>
) : Program {
    override fun source() = blocks.joinToString("\n") { it.source() }

    // No sé si tiene mucho sentido este método... rellena los huecos entre bloques usando 0s
    override fun binary(): List<UByte> {
        val startMem = blocks.minOf { it.org.toInt() }
        val endMem = blocks.maxOf { it.org.toInt() + it.binary().size }
        val mem = MutableList<UByte>(endMem - startMem) {
            0u
        }
        blocks.forEach {
            var currentPos = it.org.toInt() - startMem
            for (b in it.binary()) {
                mem[currentPos] = b
                currentPos++
            }
        }
        return mem
    }

    override fun writeTo(snapshot: Snapshot) {
        blocks.forEach {
            snapshot.memory.update(it.org, it.binary())
        }
    }
}