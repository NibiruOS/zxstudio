package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.FLASH

data class Flash(val value: NumericExpression) : BaseStatement(FLASH, value)