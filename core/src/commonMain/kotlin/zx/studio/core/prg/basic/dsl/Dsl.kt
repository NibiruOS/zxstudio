package zx.studio.core.prg.basic.dsl

import zx.studio.core.prg.basic.model.BasicProgram

fun sinclairBasic(
    initializer: BasicProgramBuilder.() -> Unit
): BasicProgram {
    return BasicProgramBuilder().apply(initializer).build()
}