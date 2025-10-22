package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.AT

data class At(
    private val row: NumericExpression,
    private val column: NumericExpression
) : BaseFunction(AT, row, column), Expression