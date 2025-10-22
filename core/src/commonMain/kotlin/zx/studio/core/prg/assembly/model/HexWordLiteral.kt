package zx.studio.core.prg.assembly.model

import zx.studio.core.memory.toUBytes

class HexWordLiteral(val value: UShort) : NumberLiteral {
    override fun source() = "$${value.toString(16)}"
    override fun binary() = value.toUBytes()
}