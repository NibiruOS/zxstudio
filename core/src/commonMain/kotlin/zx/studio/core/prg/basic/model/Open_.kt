package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.OPEN_

data class Open_(
    private val stream: NumericExpression,
    private val channel: StringExpression
) : BaseStatement(OPEN_, stream, channel)