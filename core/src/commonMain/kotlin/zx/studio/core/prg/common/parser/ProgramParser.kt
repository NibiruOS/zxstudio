package zx.studio.core.prg.common.parser

import zx.studio.core.prg.basic.model.BasicProgram
import zx.studio.core.prg.basic.parser.BasicProgramParser
import zx.studio.core.prg.common.model.Program

interface ProgramParser<T : Program> {
    fun parse(source: String): T
}

fun Program.parser() = when (this) {
    is BasicProgram -> BasicProgramParser()
    else -> throw IllegalArgumentException("Unsupported program type: $this")
}