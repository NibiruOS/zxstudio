package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.CLEAR

data class Clear(private val ramptop: NumericExpression?) :
    BaseStatement(CLEAR, *ramptop.asArray())