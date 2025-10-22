package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.INVERSE

data class Inverse(val flag: NumericExpression) : BaseStatement(INVERSE, flag)