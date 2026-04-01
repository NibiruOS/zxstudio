package zx.studio.core.prg.assembly.dsl

import zx.studio.core.prg.assembly.model.AssemblyProgram

fun assembly(
    initializer: AssemblyProgramBuilder.() -> Unit
): AssemblyProgram {
    return AssemblyProgramBuilder().apply(initializer).build()
}