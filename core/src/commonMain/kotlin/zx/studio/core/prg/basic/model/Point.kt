package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.POINT

data class Point(
    private val x: NumericExpression,
    private val y: NumericExpression
) : BaseFunction(POINT, x, y), NumericExpression