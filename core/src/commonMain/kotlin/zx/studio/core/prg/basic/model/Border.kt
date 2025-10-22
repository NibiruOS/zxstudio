package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.BORDER

data class Border(private val color: NumericExpression) : BaseStatement(BORDER, color)