package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.ABS

data class Abs(private val value: NumericExpression) : BaseFunction(ABS, value), NumericExpression