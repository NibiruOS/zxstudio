package zx.studio.api.data

import zx.studio.db.Program

interface ProgramDao {
    suspend fun allNames(): List<String>
    suspend fun save(name: String, type: Int, code: String)
    suspend fun findByName(name: String): Program
}