package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.PLOT
import zx.studio.core.prg.common.model.CodeElement

data class Plot(
    private val statement: Statement?,
    private val x: NumericExpression,
    private val y: NumericExpression,
) : CodeElement {
    override fun source() = "${PLOT.text} ${statement?.run { "${source()};" } ?: ""}${x.source()},${y.source()}"
    override fun binary() = listOf(PLOT.value)
}