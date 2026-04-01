package zx.studio.core.prg.common.model

import zx.studio.core.memory.Snapshot

interface SnapshotUpdater {
    fun writeTo(snapshot: Snapshot)
}