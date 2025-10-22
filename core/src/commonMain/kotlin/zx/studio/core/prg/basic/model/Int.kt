package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.INT

data class Int(private val value: NumericExpression) : BaseFunction(INT, value), NumericExpression