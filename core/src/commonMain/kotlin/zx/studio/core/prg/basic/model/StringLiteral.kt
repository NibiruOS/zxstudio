package zx.studio.core.prg.basic.model

import zx.studio.core.memory.toAscii

data class StringLiteral(val value: String) : StringExpression {
    override fun source() = "\"$value\""
    override fun binary() = source().toAscii()
}