package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.PAPER

data class Paper(private val color: NumericExpression) : BaseStatement(PAPER, color)