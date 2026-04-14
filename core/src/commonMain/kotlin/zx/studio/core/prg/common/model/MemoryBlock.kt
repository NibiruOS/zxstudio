package zx.studio.core.prg.common.model

import zx.studio.core.memory.Snapshot

@OptIn(ExperimentalUnsignedTypes::class)
open class MemoryBlock(
    private val address: UShort,
    private val bytes: UByteArray
) : BinaryBlock, SnapshotUpdater {
    override fun binary() = bytes.toList()

    override fun writeTo(snapshot: Snapshot) {
        snapshot.memory.update(address, binary())
    }
}