package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.ATN

data class Atn(private val value: NumericExpression) : BaseFunction(ATN, value), NumericExpression