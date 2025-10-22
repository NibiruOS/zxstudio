package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.PRINT

data class Print(val data: Expression) : Statement {
    override fun source() = "${PRINT.text} ${data.source()}"
    override fun binary() = listOf(PRINT.value) + data.binary()
}