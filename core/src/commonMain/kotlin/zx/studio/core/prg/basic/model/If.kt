package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.IF
import zx.studio.core.memory.Token.THEN

data class If(
    private val condition: NumericExpression,
    private val statement: Statement,
    private val elseStatement: Statement?
) : Statement {
    override fun source() =
        "${IF.text} ${condition.source()}  ${THEN.text} ${statement.source()}${elseStatement?.run { " : ${source()}" } ?: ""}"

    override fun binary() = listOf(IF.value)
}