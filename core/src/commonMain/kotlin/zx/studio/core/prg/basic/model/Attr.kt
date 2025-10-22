package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.ATTR

data class Attr(
    private val row: NumericExpression,
    private val column: NumericExpression
) : BaseBracketFunction(ATTR, row, column), NumericExpression