package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.CIRCLE

data class Circle(
    private val x: NumericExpression,
    private val y: NumericExpression,
    private val z: NumericExpression
) : BaseBracketFunction(CIRCLE, x, y, z), NumericExpression