package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.SAVE
import zx.studio.core.prg.common.model.CodeElement

data class Save(val borrame: Int) : CodeElement {
    override fun source() = SAVE.text
    override fun binary() = listOf(SAVE.value)
}