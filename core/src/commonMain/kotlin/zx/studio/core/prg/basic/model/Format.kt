package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.FORMAT

data class Format(
    private val channel: StringExpression,
    private val microdirve: NumericExpression,
    private val file: StringExpression
) : BaseSemicolonStatement(FORMAT, channel, microdirve, file)