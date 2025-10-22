package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.DATA
import zx.studio.core.memory.Token.LOAD

data class LoadData(
    private val filename: StringExpression,
    private val variable: String
) : Statement {
    override fun source() = "${LOAD.text} ${filename.source()} ${DATA.text} $variable()"
    override fun binary() = listOf(LOAD.value)
}

