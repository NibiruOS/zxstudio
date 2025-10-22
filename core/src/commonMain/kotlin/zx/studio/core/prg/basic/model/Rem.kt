package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.REM
import zx.studio.core.prg.common.model.CodeElement

data class Rem(val borrame: Int) : CodeElement {
    override fun source() = REM.text
    override fun binary() = listOf(REM.value)
}