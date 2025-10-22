package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.MOVE
import zx.studio.core.memory.Token.TO

// TODO: Establecer los tipos correctos para source y destination
data class Move(
    private val source: String,
    private val destination: String
) : Statement {
    override fun source() = "${MOVE.text} $source $TO $destination"
    override fun binary() = listOf(MOVE.value)
}