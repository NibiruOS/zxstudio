package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.TAN
import zx.studio.core.prg.common.model.CodeElement

data class Tan(val borrame: Int) : CodeElement {
    override fun source() = TAN.text
    override fun binary() = listOf(TAN.value)
}