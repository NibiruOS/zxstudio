package zx.studio.core.file

import zx.studio.core.memory.Snapshot

enum class SnapshotFileType(val extension: String) {
    SNA("sna") {
        override fun toSnapshot(bytes: List<UByte>) = bytes.readSna()
        override fun fromSnapshot(snapshot: Snapshot) = snapshot.toSna()
    },
    Z80("z80") {
        override fun toSnapshot(bytes: List<UByte>) = bytes.readSna()
        override fun fromSnapshot(snapshot: Snapshot) = snapshot.toZ80V3(true)
    };

    abstract fun toSnapshot(bytes: List<UByte>): Snapshot
    abstract fun fromSnapshot(snapshot: Snapshot): List<UByte>
}