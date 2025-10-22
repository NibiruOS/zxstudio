package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.ERASE

data class Erase(
    private val channel: StringExpression,
    private val microdirve: NumericExpression,
    private val file: StringExpression
) : BaseSemicolonStatement(ERASE, channel, microdirve, file)