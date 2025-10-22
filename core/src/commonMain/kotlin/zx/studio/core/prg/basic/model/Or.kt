package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.OR

data class Or(
    private val firstParam: Expression,
    private val secondParam: Expression
) : BaseInlineFunction(OR, firstParam, secondParam), NumericExpression