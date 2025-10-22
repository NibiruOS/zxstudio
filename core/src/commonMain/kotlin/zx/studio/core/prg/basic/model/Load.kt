package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.LOAD

data class Load(private val filename: StringExpression) : Statement {
    override fun source() = "${LOAD.text} ${filename.source()}"
    override fun binary() = listOf(LOAD.value)
}

