package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.NUMBER_MARKER
import zx.studio.core.memory.to5BytesFloat
import zx.studio.core.memory.toAscii

class FloatLiteral(val value: Float) : NumberLiteral {
    override fun source() = "$value"
    override fun binary() = value.toAscii() +
            listOf(NUMBER_MARKER.value) +
            value.to5BytesFloat()
}