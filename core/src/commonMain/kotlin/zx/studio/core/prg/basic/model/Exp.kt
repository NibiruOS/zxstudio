package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.EXP

data class Exp(val exponent: NumericExpression) : BaseFunction(EXP, exponent), NumericExpression