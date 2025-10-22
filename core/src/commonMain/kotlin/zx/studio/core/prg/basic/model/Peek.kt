package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.PEEK

data class Peek(val address: NumericExpression) : BaseFunction(PEEK, address), NumericExpression