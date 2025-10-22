package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.DRAW

data class Draw(
    private val x: NumericExpression,
    private val y: NumericExpression,
    private val z: NumericExpression?
) : BaseStatement(DRAW, *listOf(x, y).toTypedArray() + z.asArray())