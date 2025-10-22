package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.GO_SUB

data class Gosub(val lineNumber: NumericExpression) : BaseStatement(GO_SUB, lineNumber)