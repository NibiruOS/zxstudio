package zx.studio.api.data

import zx.studio.db.Snapshot

interface SnapshotDao {
    suspend fun allNames(): List<String>
    suspend fun save(name: String, memory: ByteArray)
    suspend fun findByName(name: String): Snapshot
}