package zx.studio.impl.business

import zx.studio.api.buisiness.ProgramManager
import zx.studio.api.data.ProgramDao
import zx.studio.core.prg.common.model.ProgramType

class ProgramManagerImpl(private val dao: ProgramDao) : ProgramManager {
    override suspend fun allNames() = dao.allNames()
    override suspend fun save(name: String, type: ProgramType, code: String) {
        dao.save(
            name,
            type.ordinal,
            code
        )
    }

    @OptIn(ExperimentalUnsignedTypes::class)
    override suspend fun findByName(name: String) = dao.findByName(name)
        .run {
            Pair(ProgramType.entries[type.toInt()], code)
        }
}