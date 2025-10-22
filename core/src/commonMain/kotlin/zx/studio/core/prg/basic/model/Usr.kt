package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.USR
import zx.studio.core.prg.common.model.CodeElement

data class Usr(val address: NumericExpression) : NumericExpression {
    override fun source() = "${USR.text} ${address.source()}"
    override fun binary() = listOf(USR.value) + address.binary()
}