package zx.studio.core.prg.assembly.dsl.oo

import zx.studio.core.prg.assembly.dsl.AssemblyProgramBuilder

data class AsmClassInstance(
    private val assembly: AssemblyProgramBuilder,
    private val fields: List<TypedField>,
    private val bodyBlock: AssemblyProgramBuilder.(AsmObjectInstance) -> Unit
) {
    private val fieldToClassInstance = fields.mapNotNull {
        val type = it.type
        if (type is AsmClass) {
            it to type.load(assembly)
        } else {
            null
        }
    }.toMap()

    fun reference() = reference(0u)

    fun reference(baseOffset: UShort) = AsmObjectInstance(assembly, fields, fieldToClassInstance, baseOffset)

    fun define() {
        bodyBlock(assembly, reference())
    }
}