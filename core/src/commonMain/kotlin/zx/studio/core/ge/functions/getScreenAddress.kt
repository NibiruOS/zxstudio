package zx.studio.core.ge.functions

import zx.studio.core.ge.GeLabels.GET_SCREEN_ADDRESS
import zx.studio.core.prg.assembly.dsl.AssemblyProgramBuilder
import zx.studio.core.prg.assembly.dsl.EightBitRegister
import zx.studio.core.prg.assembly.dsl.EightBitRegister.*

fun AssemblyProgramBuilder.getScreenAddressDefinition() {
    label(GET_SCREEN_ADDRESS)
    // Input: D = Y (pixels, 0-191), E = X (pixels, 0-255)
    // Output: VRAM address in HL

    // Step 1: H
    // H is: 0 1 0 Y7 Y6 Y2 Y1 Y0
    LD(A, D)
    AND(0x07u)          // Isolate Y2 Y1 Y0
    OR(0x40u)           // Adding screen base ($4000)
    LD(H, A)      // H = 0 1 0 0 0 Y2 Y1 Y0

    LD(A, D)
    AND(0xC0u)          // A = Y7 Y6 000000
    RRCA(); RRCA(); RRCA() // Bits 4 and 3 shift
    OR(H)
    LD(H, A)

    // Step 2: Compute L (Y5 Y4 Y3 X7 X6 X5 X4 X3)
    LD(A, D)
    AND(0x38u)          // A = 00 Y5 Y4 Y3 000
    RLCA(); RLCA()             // Left shift yo get Y5 Y4 Y3 00000
    LD(L, A)

    LD(A, E)
    SRL(A); SRL(A); SRL(A)  // X / 8 to get collum
    AND(0x1Fu)
    OR(L)
    LD(L, A)

    RET()
}

fun AssemblyProgramBuilder.getScreenAddress() {
    CALL(GET_SCREEN_ADDRESS)
}

fun AssemblyProgramBuilder.getScreenAddress(
    xReg: EightBitRegister,
    yReg: EightBitRegister
) {

    LD(D, yReg)
    LD(E, xReg)
    getScreenAddress()
}

fun AssemblyProgramBuilder.getScreenAddress(
    x: UByte,
    y: UByte
) {

    LD(D, y)
    LD(E, x)
    getScreenAddress()
}
