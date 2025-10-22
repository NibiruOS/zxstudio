package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.NEXT

data class Next(private val variable: String) : Statement {
    override fun source() = "${NEXT.text} $variable"
    override fun binary() = listOf(NEXT.value)
}