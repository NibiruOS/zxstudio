package zx.studio.core.prg.assembly.dsl.oo

enum class PrimitiveAsmType(override val size: UShort) : AsmType {
    BYTE(1u),
    WORD(2u)
}