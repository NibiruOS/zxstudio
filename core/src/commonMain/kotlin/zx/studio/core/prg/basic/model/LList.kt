package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.LLIST

data class LList(private val lineNumber: NumericExpression) : BaseStatement(LLIST, lineNumber)