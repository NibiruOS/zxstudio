package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.CLOSE_

data class Close_(private val stream: NumericExpression) : BaseStatement(CLOSE_, stream)