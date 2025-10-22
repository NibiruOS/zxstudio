package zx.studio.api.buisiness

import zx.studio.core.memory.Snapshot

interface SnapshotManager {
    suspend fun allNames(): List<String>
    suspend fun save(name: String, snapshot: Snapshot)
    suspend fun findByName(name: String): Snapshot
}