package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.BEEP

data class Beep(
    private val duration: NumericExpression,
    private val pitch: NumericExpression
) : BaseStatement(BEEP, duration, pitch)