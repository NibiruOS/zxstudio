package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.TAB
import zx.studio.core.prg.common.model.CodeElement

data class Tab(val borrame: Int) : CodeElement {
    override fun source() = TAB.text
    override fun binary() = listOf(TAB.value)
}