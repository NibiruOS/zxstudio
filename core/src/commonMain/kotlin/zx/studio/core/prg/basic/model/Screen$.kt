package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.`SCREEN$`
import zx.studio.core.prg.common.model.CodeElement

data class `Screen$`(val borrame: Int) : CodeElement {
    override fun source() = `SCREEN$`.text
    override fun binary() = listOf(`SCREEN$`.value)
}