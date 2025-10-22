package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.NOT

data class Not(private val value: NumericExpression) : BaseFunction(NOT, value), NumericExpression