package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.OUT

data class Out(
    private val port: NumericExpression,
    private val value: NumericExpression
) : BaseStatement(OUT, port, value)