package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.CODE

data class Code(private val value: StringExpression) : BaseFunction(CODE, value), NumericExpression
