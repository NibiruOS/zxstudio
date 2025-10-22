package zx.studio.impl.business

import zx.studio.api.buisiness.SnapshotManager
import zx.studio.api.data.SnapshotDao
import zx.studio.core.file.readSna
import zx.studio.core.file.toSna
import zx.studio.core.memory.Snapshot

class SnapshotManagerImpl(private val dao: SnapshotDao) : SnapshotManager {
    override suspend fun allNames() = dao.allNames()

    @OptIn(ExperimentalUnsignedTypes::class)
    override suspend fun save(name: String, snapshot: Snapshot) = dao.save(
        name,
        snapshot.toSna()
            .toUByteArray()
            .toByteArray()
    )

    @OptIn(ExperimentalUnsignedTypes::class)
    override suspend fun findByName(name: String) = dao.findByName(name)
        .memory
        .toUByteArray()
        .toList()
        .readSna()
}