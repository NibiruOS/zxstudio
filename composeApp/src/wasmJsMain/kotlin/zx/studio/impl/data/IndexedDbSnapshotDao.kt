@file:OptIn(ExperimentalWasmJsInterop::class)

package zx.studio.impl.data

import zx.studio.api.data.SnapshotDao
import zx.studio.db.Snapshot
import zx.studio.impl.data.domain.JsSnapshot
import zx.studio.impl.data.domain.createSnapshot

class IndexedDbSnapshotDao(
    private val db: IndexedDb,
    private val storeName: String
) : SnapshotDao {
    override suspend fun allNames() = db.getAllData<JsSnapshot>(storeName).map {
        it.name
    }

    override suspend fun save(name: String, memory: ByteArray) =
        db.putData(storeName, name, createSnapshot(name, memory.map {
            it.toInt().toJsNumber()
        }.toJsArray()))

    override suspend fun findByName(name: String) =
        db.getData<JsSnapshot>(storeName, name)!!.run {
            Snapshot(
                name, memory.toList()
                    .map { it.toInt().toByte() }
                    .toByteArray()
            )
        }
}
