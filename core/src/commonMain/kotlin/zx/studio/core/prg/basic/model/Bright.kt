package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.BRIGHT

data class Bright(private val value: NumericExpression) : BaseStatement(BRIGHT, value)