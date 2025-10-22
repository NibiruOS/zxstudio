package zx.studio.impl.data

import zx.studio.api.data.ProgramDao
import zx.studio.db.Program
import zx.studio.impl.data.domain.JsProgram
import zx.studio.impl.data.domain.createProgram


@OptIn(ExperimentalWasmJsInterop::class)
class IndexedDbProgramDao(
    private val db: IndexedDb,
    private val storeName: String
) : ProgramDao {

    override suspend fun allNames() = db.getAllData<JsProgram>(storeName).map {
        it.name
    }

    override suspend fun save(name: String, type: Int, code: String) =
        db.putData(storeName, name, createProgram(name, type, code))

    override suspend fun findByName(name: String) =
        db.getData<JsProgram>(storeName, name)!!.run { Program(name, type.toLong(), code) }
}
