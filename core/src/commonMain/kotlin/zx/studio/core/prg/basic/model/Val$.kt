package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.`VAL$`
import zx.studio.core.prg.common.model.CodeElement

data class `Val$`(val borrame: Int) : CodeElement {
    override fun source() = `VAL$`.text
    override fun binary() = listOf(`VAL$`.value)
}