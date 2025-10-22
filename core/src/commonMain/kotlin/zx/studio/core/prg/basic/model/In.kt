package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.IN

data class In(private val port: NumericExpression) : BaseFunction(IN, port), NumericExpression