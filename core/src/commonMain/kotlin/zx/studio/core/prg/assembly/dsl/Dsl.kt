package zx.studio.core.prg.assembly.dsl

import zx.studio.core.prg.assembly.model.AssemblyProgram

fun <L : Enum<L>> assembly(
    initializer: AssemblyProgramBuilder<L>.() -> Unit
): AssemblyProgram {
    return AssemblyProgramBuilder<L>().apply(initializer).build()
}