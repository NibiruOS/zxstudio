package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.RANDOMIZE

data class Randomize(val data: Expression) : Statement {
    override fun source() = "${RANDOMIZE.text} ${data.source()}"
    override fun binary() = listOf(RANDOMIZE.value) + data.binary()
}