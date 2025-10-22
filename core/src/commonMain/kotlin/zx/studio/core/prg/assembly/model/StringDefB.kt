package zx.studio.core.prg.assembly.model

import zx.studio.core.memory.toAscii
import zx.studio.core.prg.assembly.model.Token.DEFB

class StringDefB(val value: String) : AssemblyLine {
    override fun source() = "${DEFB.name} \"$value\""

    override fun binary() = value.toAscii()
}