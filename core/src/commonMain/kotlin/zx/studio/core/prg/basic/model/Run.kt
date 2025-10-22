package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.RUN
import zx.studio.core.prg.common.model.CodeElement

data class Run(val borrame: Int) : CodeElement {
    override fun source() = RUN.text
    override fun binary() = listOf(RUN.value)
}