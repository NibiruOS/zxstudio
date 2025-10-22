package zx.studio.api.buisiness

import zx.studio.core.prg.common.model.ProgramType

interface ProgramManager {
    suspend fun allNames(): List<String>
    suspend fun save(name: String, type: ProgramType, code: String)
    suspend fun findByName(name: String): Pair<ProgramType, String>
}