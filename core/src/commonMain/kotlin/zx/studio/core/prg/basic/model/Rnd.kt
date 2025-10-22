package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.RND
import zx.studio.core.prg.common.model.CodeElement

data class Rnd(val borrame: Int) : CodeElement {
    override fun source() = RND.text
    override fun binary() = listOf(RND.value)
}