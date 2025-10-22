package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.READ
import zx.studio.core.prg.common.model.CodeElement

data class Read(val borrame: Int) : CodeElement {
    override fun source() = READ.text
    override fun binary() = listOf(READ.value)
}