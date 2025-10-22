package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.GO_TO

data class Goto(val lineNumber: NumericExpression) : BaseStatement(GO_TO, lineNumber)