package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.OVER

data class Over(private val value: NumericExpression) : BaseStatement(OVER, value)