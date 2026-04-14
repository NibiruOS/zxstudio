package zx.studio.core.prg.assembly.model

data class RelativeLabelAddress(
    private val labelName: String,
    private val offset: Byte
) : Expression {
    override fun source() = labelName

    override fun binary() = listOf(offset.toUByte())
}
