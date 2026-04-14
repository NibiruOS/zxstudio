package zx.studio.core.prg.assembly.dsl.oo

import zx.studio.core.prg.assembly.dsl.AssemblyProgramBuilder

data class AsmClass(
    private val fields: List<TypedField>,
    private val bodyBlock: AssemblyProgramBuilder.(AsmObjectInstance) -> Unit
) : AsmType {
    override val size: UShort
        get() = fields.sumOf { it.type.size.toInt() }.toUShort()

    fun load(assembly: AssemblyProgramBuilder) = AsmClassInstance(assembly, fields, bodyBlock)
}

fun AssemblyProgramBuilder.load(asmClass: AsmClass) = asmClass.load(this)
