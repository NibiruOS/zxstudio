package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.LOAD
import zx.studio.core.memory.Token.`SCREEN$`

data class LoadScreen(
    val filename: StringExpression
) : Statement {
    override fun source() = "${LOAD.text} ${filename.source()} ${`SCREEN$`.text}"
    override fun binary() = listOf(LOAD.value)
}

