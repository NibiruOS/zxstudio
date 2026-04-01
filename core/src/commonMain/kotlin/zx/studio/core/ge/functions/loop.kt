package zx.studio.core.ge.functions

import zx.studio.core.prg.assembly.common.randomLabel
import zx.studio.core.prg.assembly.dsl.AssemblyProgramBuilder
import zx.studio.core.prg.assembly.dsl.EightBitRegister.A
import zx.studio.core.prg.assembly.dsl.EightBitRegister.B
import zx.studio.core.prg.assembly.dsl.SixBitRegister.BC
import kotlin.uuid.ExperimentalUuidApi

fun AssemblyProgramBuilder.repeatMacro(
    times: UByte,
    block: AssemblyProgramBuilder.() -> Unit
) {
    LD(B, times)           // Cargamos el contador en B
    repeatMacro(block)
}

@OptIn(ExperimentalUuidApi::class)
fun AssemblyProgramBuilder.repeatMacro(
    block: AssemblyProgramBuilder.() -> Unit
) {
    val loopLabel = randomLabel()
    val endLabel = randomLabel()

    LD(A, B)
    OR(A)
    `JR Z`(endLabel)

    label(loopLabel)
    PUSH(BC)
    block()
    POP(BC)

    DJNZ(loopLabel)
    label(endLabel)
}

