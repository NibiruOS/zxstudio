package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.BIN

data class Bin(val data: UShort) : NumericExpression {
    override fun source() = "${BIN.text} ${data.toString(2)}"
    override fun binary() = listOf(BIN.value)
}