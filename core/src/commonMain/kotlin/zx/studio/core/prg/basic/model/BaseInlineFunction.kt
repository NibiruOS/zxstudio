package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token

open class BaseInlineFunction(
    private val token: Token,
    private val firstParam: Expression,
    private val secondParam: Expression
) : Expression {
    override fun source() = "${firstParam.source()} ${token.text} ${secondParam.source()}"
    override fun binary() = listOf(token.value) + firstParam.binary() + secondParam.binary()
}