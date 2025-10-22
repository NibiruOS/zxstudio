package zx.studio.core.prg.assembly.model

import zx.studio.core.prg.assembly.model.Token.DEFB

data class DefB(val values: List<NumericExpression>) : AssemblyLine {
    override fun source() = "${DEFB.name} ${values.joinToString(", ") { it.source() }}"

    override fun binary() = values.flatMap { it.binary() }
}