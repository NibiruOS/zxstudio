package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.AND

data class And(
    private val firstParam: Expression,
    private val secondParam: Expression
) : BaseInlineFunction(AND, firstParam, secondParam), NumericExpression
