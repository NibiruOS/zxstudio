package zx.studio.impl.data

import app.cash.sqldelight.async.coroutines.awaitAsList
import app.cash.sqldelight.async.coroutines.awaitAsOne
import zx.studio.api.data.ProgramDao
import zx.studio.db.ProgramQueries

class SqlProgramDao(private val queries: ProgramQueries) : ProgramDao {
    override suspend fun allNames() = queries
        .selectAllProgramNames()
        .awaitAsList()

    override suspend fun save(name: String, type: Int, code: String) {
        if (queries.selectProgramByName(name).awaitAsList().isEmpty()) {
            queries.insertProgram(name, type.toLong(), code)
        } else {
            queries.updateProgramByName(type.toLong(), code, name)
        }
    }

    override suspend fun findByName(name: String) = queries
        .selectProgramByName(name)
        .awaitAsOne()
}