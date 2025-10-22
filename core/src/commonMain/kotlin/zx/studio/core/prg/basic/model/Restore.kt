package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.RESTORE
import zx.studio.core.prg.common.model.CodeElement

data class Restore(val borrame: Int) : CodeElement {
    override fun source() = RESTORE.text
    override fun binary() = listOf(RESTORE.value)
}