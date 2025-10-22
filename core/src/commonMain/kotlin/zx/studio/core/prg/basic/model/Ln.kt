package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.LN

data class Ln(private val value: NumericExpression) : BaseFunction(LN, value), NumericExpression