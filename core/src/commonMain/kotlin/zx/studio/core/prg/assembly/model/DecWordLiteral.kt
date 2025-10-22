package zx.studio.core.prg.assembly.model

import zx.studio.core.memory.toUBytes

data class DecWordLiteral(val value: UShort) : NumberLiteral {
    override fun source() = "$value"
    override fun binary() = value.toUBytes()
}