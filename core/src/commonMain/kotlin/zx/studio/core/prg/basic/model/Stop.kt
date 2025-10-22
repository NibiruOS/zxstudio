package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.STOP
import zx.studio.core.prg.common.model.CodeElement

data class Stop(val borrame: Int) : CodeElement {
    override fun source() = STOP.text
    override fun binary() = listOf(STOP.value)
}