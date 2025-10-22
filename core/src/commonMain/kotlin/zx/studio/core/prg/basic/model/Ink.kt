package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.INK

data class Ink(private val color: NumericExpression) : BaseStatement(INK, color)