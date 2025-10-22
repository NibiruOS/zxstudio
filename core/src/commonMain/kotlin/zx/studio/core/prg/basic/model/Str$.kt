package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.`STR$`
import zx.studio.core.prg.common.model.CodeElement

data class `Str$`(val borrame: Int) : CodeElement {
    override fun source() = `STR$`.text
    override fun binary() = listOf(`STR$`.value)
}