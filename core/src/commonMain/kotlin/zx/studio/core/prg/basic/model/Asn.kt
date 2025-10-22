package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.ASN

data class Asn(private val value: NumericExpression) : BaseFunction(ASN, value), NumericExpression