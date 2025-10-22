package zx.studio.core.prg.common.model

import zx.studio.core.prg.assembly.parser.AssemblyProgramParser
import zx.studio.core.prg.basic.parser.BasicProgramParser
import zx.studio.core.prg.common.parser.ProgramParser

enum class ProgramType(val description: String, val extension: String) {
    BASIC("Basic", "bas") {
        override fun parser() = BasicProgramParser()
    },
    ASSEMBLY("Assembly", "asm") {
        override fun parser() = AssemblyProgramParser()
    };

    abstract fun parser(): ProgramParser<*>
}