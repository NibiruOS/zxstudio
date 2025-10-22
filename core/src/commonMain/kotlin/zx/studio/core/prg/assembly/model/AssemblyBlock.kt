package zx.studio.core.prg.assembly.model

import zx.studio.core.prg.assembly.model.Token.ORG
import zx.studio.core.prg.common.model.CodeElement

data class AssemblyBlock(val org: UShort, val lines: List<AssemblyLine>) : CodeElement {
    override fun source() =
        "${ORG.name} $${org.toString(16)}${if (lines.isEmpty()) "" else "\n" + lines.joinToString("\n") { it.source() }}"

    override fun binary() = lines.flatMap { it.binary() }
}
