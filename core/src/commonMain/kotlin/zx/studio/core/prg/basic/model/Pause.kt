package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.PAUSE

data class Pause(private val frames: NumericExpression) : BaseStatement(PAUSE, frames)