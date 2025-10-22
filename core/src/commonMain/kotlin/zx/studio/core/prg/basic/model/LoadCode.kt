package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.CODE
import zx.studio.core.memory.Token.LOAD

data class LoadCode(
    private val filename: StringExpression,
    private val start: NumericExpression?,
    private val length: NumericExpression?
) : Statement {
    override fun source() =
        "${LOAD.text} ${filename.source()} ${CODE.text}${start?.run { " ${source()}" } ?: ""}${length?.run { ",${source()}" } ?: ""}"

    override fun binary() = listOf(LOAD.value)
}

