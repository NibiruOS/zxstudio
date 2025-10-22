package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.ACS

data class Acs(private val value: NumericExpression) : BaseFunction(ACS, value), NumericExpression