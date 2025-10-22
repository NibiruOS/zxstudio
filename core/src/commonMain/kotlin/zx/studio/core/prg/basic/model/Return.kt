package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.RETURN
import zx.studio.core.prg.common.model.CodeElement

data class Return(val borrame: Int) : CodeElement {
    override fun source() = RETURN.text
    override fun binary() = listOf(RETURN.value)
}