package zx.studio.core.prg.assembly.model

class DecByteLiteral(val value: UByte) : NumberLiteral {
    override fun source() = "$value"
    override fun binary() = listOf(value)
}