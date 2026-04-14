package zx.studio.core.prg.assembly.dsl

sealed interface RegisterMemoryReference {
    val register: SixBitRegister
    val refName: String
}

data class UnindexedRegisterMemoryReference(
    override val register: SixBitRegister
) : RegisterMemoryReference {
    override val refName = "(${register.name})"
}

data class IndexedRegisterMemoryReference(
    override val register: SixBitRegister,
    val index: UByte
) : RegisterMemoryReference {
    override val refName = "(${register.name}+$PLACEHOLDER)"
}