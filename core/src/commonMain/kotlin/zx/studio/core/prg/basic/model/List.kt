package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.LIST

data class List(private val lineNumber: NumericExpression) : BaseStatement(LIST, lineNumber)