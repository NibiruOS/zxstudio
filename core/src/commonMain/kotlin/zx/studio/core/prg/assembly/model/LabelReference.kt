package zx.studio.core.prg.assembly.model

import zx.studio.core.memory.toUBytes

data class LabelReference(val label: Label) : NumericExpression {
    override fun source() = label.name

    override fun binary() = label.address.toUBytes()
}
