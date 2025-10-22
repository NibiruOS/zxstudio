package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.LET
import zx.studio.core.memory.toAscii

data class Let(
    private val variable: Variable,
    private val value: Expression,
) : Statement {
    override fun source() = "${LET.text} ${variable.source()} = ${value.source()}"
    override fun binary() = listOf(LET.value) +
            variable.binary() +
            "=".toAscii() +
            value.binary()
}