package zx.studio.core.ge.functions

import zx.studio.core.ge.GeLabels.*
import zx.studio.core.ge.functions.Sprite.*
import zx.studio.core.prg.assembly.dsl.AssemblyProgramBuilder
import zx.studio.core.prg.assembly.dsl.EightBitRegister.*
import zx.studio.core.prg.assembly.dsl.SixBitRegister
import zx.studio.core.prg.assembly.dsl.SixBitRegister.*
import zx.studio.core.prg.assembly.dsl.oo.*

enum class Sprite(override val type: AsmType) : TypedField {
    POSITION(Position.asmClass),
    DATA(BlockAsmType(64u)),
    BACK_BUF(BlockAsmType(48u));

    companion object {
        val asmClass = AsmClass(entries) {
            val spriteObject = SpriteObject(it)
            drawSpriteDefinition(spriteObject)
            restoreBackgroundDefinition(spriteObject)
        }
    }
}

fun AssemblyProgramBuilder.spriteClass() = SpriteClass(load(Sprite.asmClass))

data class SpriteClass(private val spriteClass: AsmClassInstance) {
    fun reference() = SpriteObject(spriteClass.reference())
    fun define() = spriteClass.define()
}

data class SpriteObject(private val sprite: AsmObjectInstance) {
    val position = PositionObject(sprite.dot(POSITION))

    fun new() = sprite.new()

    fun getDataAddress(outputRegister: SixBitRegister) {
        sprite.getAddress(DATA, outputRegister)
    }

    fun getDataOffset() =
        sprite.getFieldOffset(DATA)

    fun getBackgroundBufferAddress(outputRegister: SixBitRegister) {
        sprite.getAddress(BACK_BUF, outputRegister)
    }

    fun draw() {
        sprite.invoke(DRAW_SPRITE)
    }

    fun restoreBackground() {
        sprite.invoke(RESTORE_BACKGROUND)
    }

    fun asmApply(block: SpriteObject.() -> Unit) = apply {
        sprite.asmApply { block() }
    }
}

@OptIn(ExperimentalUnsignedTypes::class)
private fun AssemblyProgramBuilder.drawSpriteDefinition(sprite: SpriteObject) {
    label(DRAW_SPRITE)

    // Copy sprite and mask to SHIFTED_SPRITE
    sprite.getDataAddress(HL)
    LD(BC, SHIFTED_SPRITE)
    repeat(16) {
        repeat(4) {
            LD(A, ref(HL))
            LD(ref(BC), A)
            INC(HL)
            INC(BC)
        }
        LD(A, 0xFFu)
        LD(ref(BC), A) // Mask is filled with 1s
        INC(BC)
        LD(A, 0u)
        LD(ref(BC), A) // Sprite is filled with 0s
        INC(BC)
    }

    // Bit shifting
    sprite.position.getX(A)
    AND(0x07u)
    LD(B, A)
    repeatMacro {
        LD(HL, SHIFTED_SPRITE)
        repeatMacro(16u) {
            // Mask
            SCF()
            RR(ref(HL))
            INC(HL)
            INC(HL)
            RR(ref(HL))
            INC(HL)
            INC(HL)
            RR(ref(HL))
            DEC(HL)
            DEC(HL)
            DEC(HL)
            // Sprite
            SRL(ref(HL))
            INC(HL)
            INC(HL)
            RR(ref(HL))
            INC(HL)
            INC(HL)
            RR(ref(HL))
            INC(HL)
        }
    }

    // Background saving
    sprite.getDataAddress(HL)
    LD(BC, 64u)
    ADD(HL, BC)
    PUSH(HL)
    POP(BC)

    LD(HL, SHIFTED_SPRITE)


    PUSH(BC)
    PUSH(HL)

    sprite.position.getX(E)
    sprite.position.getY(D)
    getScreenAddress()
    PUSH(HL)
    POP(DE)              // DE = VRAM adress
    POP(HL)              // HL = Sprite data
    POP(BC)              // BC = Background buffer
    EXX()

    repeatMacro(16u) {
        EXX()

        repeat(3) {
            LD(A, ref(DE))
            LD(ref(BC), A)
            INC(BC)
            AND(ref(HL))
            INC(HL)
            OR(ref(HL))
            LD(ref(DE), A)
            INC(HL)
            INC(DE)
        }

        LD(A, E)
        SUB(3u)
        LD(E, A)

        computeNextScanLineMacro()

        EXX()

        LD(A, 3u)
        ADD(A, C)
        LD(C, A)
        `JR NC`(MASK_SKIP_C)
        INC(B)
        label(MASK_SKIP_C)
    }
    EXX()
    RET()
    label(SHIFTED_SPRITE)
    val zeroes = UByteArray(96) { 0u }
    DEFB(*zeroes)
}

private fun AssemblyProgramBuilder.restoreBackgroundDefinition(sprite: SpriteObject) {
    label(RESTORE_BACKGROUND)

    sprite.getBackgroundBufferAddress(HL)
    LD(A, H)
    LD(IYh, A)
    LD(A, L)
    LD(IYl, A)

    sprite.position.getX(E)
    sprite.position.getY(D)
    getScreenAddress()

    LD(B, 16u)
    label(RESTORE_LOOP)
    PUSH(BC)
    PUSH(HL)

    LD(A, ref(IY)); LD(ref(HL), A); INC(IY); INC(L)
    LD(A, ref(IY)); LD(ref(HL), A); INC(IY); INC(L)
    LD(A, ref(IY)); LD(ref(HL), A); INC(IY)

    POP(HL)

    INC(H)
    LD(A, H)
    AND(0x07u)
    `JR NZ`(RESTORE_NEXT_DONE)
    LD(A, L)
    ADD(A, 32u)
    LD(L, A)
    `JR C`(RESTORE_NEXT_DONE)
    LD(A, H)
    SUB(8u)
    LD(H, A)
    label(RESTORE_NEXT_DONE)
    POP(BC)
    DJNZ(RESTORE_LOOP)
    RET()
}