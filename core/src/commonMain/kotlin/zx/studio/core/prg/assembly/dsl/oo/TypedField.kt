package zx.studio.core.prg.assembly.dsl.oo

interface TypedField {
    val type: AsmType

    // ¿Puede este campo leerse con una sola instrucción LD?
    val isDirectlyAccessible: Boolean get() = type.size == 1u.toUShort()
}