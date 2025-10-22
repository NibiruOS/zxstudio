package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.LEN

data class Len(private val value: StringExpression) : BaseFunction(LEN, value), NumericExpression