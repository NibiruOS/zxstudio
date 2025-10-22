package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.COS

data class Cos(private val value: NumericExpression) : BaseFunction(COS, value), NumericExpression