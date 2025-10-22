package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.POKE

data class Poke(
    val address: NumericExpression,
    val value: NumericExpression
) : BaseStatement(POKE, address, value)