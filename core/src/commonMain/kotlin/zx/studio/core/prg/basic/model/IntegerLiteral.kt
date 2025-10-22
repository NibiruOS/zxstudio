package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.NUMBER_MARKER
import zx.studio.core.memory.to2Complement
import zx.studio.core.memory.toAscii

data class IntegerLiteral(val value: UShort) : NumberLiteral {
    override fun source() = "$value"
    override fun binary() = value.toInt().toAscii() +
            listOf(NUMBER_MARKER.value, 0u, if (value < 0u) 0xFFu else 0u) +
            value.to2Complement() +
            listOf(0u)
}