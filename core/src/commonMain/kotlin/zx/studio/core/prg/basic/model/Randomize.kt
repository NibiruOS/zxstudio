package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.RANDOMIZE
import zx.studio.core.prg.common.model.CodeElement

data class Randomize(val borrame: Int) : CodeElement {
    override fun source() = RANDOMIZE.text
    override fun binary() = listOf(RANDOMIZE.value)
}