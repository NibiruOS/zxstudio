package zx.studio.core.ge.functions

import zx.studio.core.prg.assembly.common.randomLabel
import zx.studio.core.prg.assembly.dsl.AssemblyProgramBuilder
import zx.studio.core.prg.assembly.dsl.EightBitRegister.*

fun AssemblyProgramBuilder.computeNextScanLineMacro() {
    val nextLineLabel = randomLabel()
    INC(D)
    LD(A, D)
    AND(0x07u)
    `JR NZ`(nextLineLabel)
    LD(A, E)
    ADD(A, 32u)
    LD(E, A)
    `JR C`(nextLineLabel)
    LD(A, D)
    SUB(8u)
    LD(D, A)
    label(nextLineLabel)
}