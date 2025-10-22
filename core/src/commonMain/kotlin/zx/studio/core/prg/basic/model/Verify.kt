package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.VERIFY
import zx.studio.core.prg.common.model.CodeElement

data class Verify(val borrame: Int) : CodeElement {
    override fun source() = VERIFY.text
    override fun binary() = listOf(VERIFY.value)
}