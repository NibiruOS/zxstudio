package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.SIN
import zx.studio.core.prg.common.model.CodeElement

data class Sin(val borrame: Int) : CodeElement {
    override fun source() = SIN.text
    override fun binary() = listOf(SIN.value)
}