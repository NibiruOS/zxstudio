package zx.studio.core.prg.assembly.model

class HexByteLiteral(val value: UByte) : NumberLiteral {
    override fun source() = "$${value.toString(16)}"
    override fun binary() = listOf(value)
}