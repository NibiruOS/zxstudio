package zx.studio.core.prg.assembly.model

data class Label(
    val name: String,
    override val address: UShort
) : AssemblyLine, HasAddress {
    override fun source() = "$name:"

    override fun binary() = listOf<UByte>()
}