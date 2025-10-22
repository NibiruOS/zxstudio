package zx.studio.impl.data

import app.cash.sqldelight.async.coroutines.awaitAsList
import app.cash.sqldelight.async.coroutines.awaitAsOne
import zx.studio.api.data.SnapshotDao
import zx.studio.db.SnapshotQueries

class SqlSnapshotDao(private val queries: SnapshotQueries) : SnapshotDao {
    override suspend fun allNames() = queries
        .selectAllSnapshotNames()
        .awaitAsList()

    override suspend fun save(name: String, memory: ByteArray) {
        if (queries.selectSnapshotByName(name).awaitAsList().isEmpty()) {
            queries.insertSnapshot(name, memory)
        } else {
            queries.updateSnapshotByName(memory, name)
        }
    }

    override suspend fun findByName(name: String) = queries
        .selectSnapshotByName(name)
        .awaitAsOne()
}