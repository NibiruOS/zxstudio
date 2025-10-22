package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.SQR
import zx.studio.core.prg.common.model.CodeElement

data class Sqr(val borrame: Int) : CodeElement {
    override fun source() = SQR.text
    override fun binary() = listOf(SQR.value)
}