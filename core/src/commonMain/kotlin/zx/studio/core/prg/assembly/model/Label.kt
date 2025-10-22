package zx.studio.core.prg.assembly.model

data class Label(val name: String, val address: UShort) : AssemblyLine {
    override fun source() = "$name:"

    override fun binary() = listOf<UByte>()
}