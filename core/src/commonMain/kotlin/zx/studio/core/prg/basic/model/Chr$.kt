package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.`CHR$`

data class `Chr$`(private val value: NumericExpression) : BaseFunction(`CHR$`, value), StringExpression