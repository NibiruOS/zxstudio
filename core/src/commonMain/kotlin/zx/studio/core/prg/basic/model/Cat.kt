package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.CAT

data class Cat(
    private val stream: NumericExpression?,
    private val microdirve: NumericExpression
) : BaseSemicolonStatement(CAT, *stream.asArray() + microdirve)