package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token

open class BaseStatement(
    private val token: Token,
    private vararg val parameters: Expression
) : Statement {
    override fun source() = "${token.text} ${parameters.joinToString(",") { it.source() }}"
    override fun binary() = listOf(token.value) + parameters.flatMap { it.binary() }
}