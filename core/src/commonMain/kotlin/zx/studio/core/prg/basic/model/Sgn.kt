package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.SGN
import zx.studio.core.prg.common.model.CodeElement

data class Sgn(val borrame: Int) : CodeElement {
    override fun source() = SGN.text
    override fun binary() = listOf(SGN.value)
}