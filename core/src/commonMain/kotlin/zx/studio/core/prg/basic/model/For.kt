package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.FOR
import zx.studio.core.memory.Token.TO

data class For(
    private val variable: String,
    private val start: NumericExpression,
    private val end: NumericExpression,
    private val step: NumericExpression?
) : Statement {
    override fun source() =
        "${FOR.text} ${variable} ${start.source()} ${TO.text} ${end.source()}${step?.run { " STEP ${source()}" } ?: ""}"

    override fun binary() = listOf(FOR.value)
}