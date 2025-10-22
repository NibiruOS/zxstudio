package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.INPUT

// TODO: falta el prompt
data class Input(
    private val variable: String,
) : Statement {
    override fun source() = "${INPUT.text} $variable"
    override fun binary() = listOf(INPUT.value)
}