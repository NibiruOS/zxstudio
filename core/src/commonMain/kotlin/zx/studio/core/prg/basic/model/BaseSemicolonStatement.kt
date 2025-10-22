package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token
import zx.studio.core.prg.common.model.CodeElement

open class BaseSemicolonStatement(
    private val token: Token,
    private vararg val parameters: CodeElement
) : Statement {
    override fun source() = "${token.text} ${parameters.joinToString(";") { it.source() }}"
    override fun binary() = listOf(token.value) + parameters.flatMap { it.binary() }
}