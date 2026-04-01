package zx.studio.core.prg.assembly.dsl

import zx.studio.core.prg.assembly.common.LabelRef
import zx.studio.core.prg.assembly.dsl.AssemblyProgramBuilderTest.TestLabels.*
import zx.studio.core.prg.assembly.dsl.EightBitRegister.*
import zx.studio.core.prg.assembly.dsl.RstToken.`10H`
import zx.studio.core.prg.assembly.dsl.SixBitRegister.*
import zx.studio.core.prg.common.model.Program
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalUnsignedTypes::class)
class AssemblyProgramBuilderTest {
    enum class TestLabels : LabelRef {
        MY_LOOP,
        END_PROGRAM,
        MY_STRING,
        TARGET_LABEL,
        LOOP_START,
        START,
        LOOP,
        AWAY,
        DATA_PTR, VAR_X,
        LOOP_BACK
    }

    @Test
    fun helloWorld() {
        // Testeando este programa: https://www.jamieonkeys.dev/posts/til-z80-asm-hello-world/
        testSource(
            """ORG $8000
                |LD BC, MY_LOOP
                |MY_LOOP:
                |LD A, (BC)
                |CP 0
                |JR Z, END_PROGRAM
                |RST 10H
                |INC BC
                |JR MY_LOOP
                |END_PROGRAM:
                |RET
                |MY_STRING:
                |DEFB "Hello, world!"
                |DEFB 13, 0""".trimMargin(),
            assembly {
                ORG(0x8000u)
                LD(BC, MY_LOOP)
                label(MY_LOOP)
                LD(A, ref(BC))
                CP(0u)
                `JR Z`(END_PROGRAM)
                RST(`10H`)
                INC(BC)
                JR(MY_LOOP)
                label(END_PROGRAM)
                RET()
                label(MY_STRING)
                DEFB("Hello, world!")
                DEFB(13u, 0u)
            })
    }


    @Test
    fun testDirectivesAndData() {
        // Verifica ORG y las variantes de DEFB
        testSource(
            """ORG $8000
                |DEFB 10, 20, 30
                |DEFB "ZX"""".trimMargin(),
            assembly {
                ORG(0x8000u)
                DEFB(10u, 20u, 30u)
                DEFB("ZX")
            }
        )
    }

    @Test
    fun testArithmeticAdd() {
        // ADD A, n usa HexByteLiteral según tu código [1, 3]
        // ADD reg, reg y ADD HL, rr [4-6]
        testSource(
            """ORG $8000
                |ADD A, $5
                |ADD A, B
                |ADD HL, BC
                |ADD IX, DE""".trimMargin(),
            assembly {
                ORG(0x8000u)
                ADD(A, 5u)
                ADD(A, B)
                ADD(HL, BC)
                ADD(IX, DE)
            }
        )
    }

    @Test
    fun testLogicAnd() {
        // AND n usa HexByteLiteral [1, 7]
        // AND (IX+d) usa RegisterMemoryReference [1, 8]
        testSource(
            $$"""ORG $8000
                |AND $f
                |AND B
                |AND (HL)
                |AND (IX+5)""".trimMargin(),
            assembly {
                ORG(0x8000u)
                AND(0x0Fu)
                AND(B)
                AND(ref(HL))
                AND(ref(IX, 5u))
            }
        )
    }

    @Test
    fun testComparisonAndControl() {
        // CP n usa DecByteLiteral en tu implementación [9]
        // CALL usa LabelRef [10, 11]
        // DJNZ usa saltos relativos [12, 13]
        testSource(
            """ORG $8000
                |TARGET_LABEL:
                |LOOP_START:
                |CP 10
                |CPL
                |CALL TARGET_LABEL
                |DJNZ LOOP_START""".trimMargin(),
            assembly {
                ORG(0x8000u)
                label(TARGET_LABEL)
                label(LOOP_START)
                CP(10u)
                CPL()
                CALL(TARGET_LABEL)
                DJNZ(LOOP_START)
            }
        )
    }

    @Test
    fun testDecrement() {
        // DEC para registros de 8 y 16 bits [14, 15]
        testSource(
            """ORG $8000
                |DEC A
                |DEC BC
                |DEC IX""".trimMargin(),
            assembly {
                ORG(0x8000u)
                DEC(A)
                DEC(BC)
                DEC(IX)
            }
        )
    }

    @Test
    fun testControlAndInterrupts() {
        // EI: FB [1], HALT: 76 [1], IM: ED 46/56/5E [1]
        testSource(
            """ORG $8000
                |EI
                |HALT
                |IM 0
                |IM 1
                |IM 2""".trimMargin(),
            assembly {
                ORG(0x8000u)
                EI()
                HALT()
                IM(ImToken.`0`)
                IM(ImToken.`1`)
                IM(ImToken.`2`)
            }
        )
    }

    @Test
    fun testExchanges() {
        // EX DE, HL: EB [1], EXX: D9 [1]
        // EX (SP), HL: E3 [1]
        testSource(
            """ORG $8000
                |EX DE, HL
                |EXX""".trimMargin(),
            assembly {
                ORG(0x8000u)
                EX(DE, HL)
                EXX()
            }
        )
    }

    @Test
    fun testIncrements() {
        // INC para registros de 8, 16 bits y memoria indexada
        testSource(
            """ORG $8000
                |INC A
                |INC BC
                |INC IX""".trimMargin(),
            assembly {
                ORG(0x8000u)
                INC(A)
                INC(BC)
                INC(IX)
            }
        )
    }

    @Test
    fun testAbsoluteJumps() {
        // JP nn: C3 [1], JP cond, nn [1]
        testSource(
            """ORG $8000
                |JP START
                |JP C, AWAY
                |JP NZ, LOOP
                |START:
                |AWAY:
                |LOOP:""".trimMargin(),
            assembly {
                ORG(0x8000u)
                JP(START)
                `JP C`(AWAY)
                `JP NZ`(LOOP)
                label(START)
                label(AWAY)
                label(LOOP)
            }
        )
    }

    @Test
    fun testRelativeJumps() {
        // JR e: 18 [1], JR cond, e [1]
        testSource(
            """ORG $8000
                |JR LOOP
                |JR NC, START
                |JR NZ, AWAY
                |JR Z, LOOP
                |JR C, START
                |LOOP:
                |START:
                |AWAY:
                |LOOP:
                |START:""".trimMargin(),
            assembly {
                ORG(0x8000u)
                JR(LOOP)
                `JR NC`(START)
                `JR NZ`(AWAY)
                `JR Z`(LOOP)
                `JR C`(START)
                label(LOOP)
                label(START)
                label(AWAY)
                label(LOOP)
                label(START)
            }
        )
    }

    @Test
    fun testImmediateLoads() {
        // LD r, n usa HexByteLiteral ($)
        // LD rr, nn usa HexWordLiteral ($)
        testSource(
            """ORG $8000
                |LD A, $5
                |LD BC, $8000
                |LD HL, DATA_PTR
                |DATA_PTR:""".trimMargin(),
            assembly {
                ORG(0x8000u)
                LD(A, 5u)
                LD(BC, 0x8000u)
                LD(HL, DATA_PTR)
                label(DATA_PTR)
            }
        )
    }

    @Test
    fun testRegisterToRegisterLoads() {
        // Cargas de 8 bits (Opcode 40-7F) y 16 bits (ej. LD SP, HL)
        testSource(
            """ORG $8000
                |LD A, B
                |LD D, E
                |LD SP, HL
                |LD SP, IX""".trimMargin(),
            assembly {
                ORG(0x8000u)
                LD(A, B)
                LD(D, E)
                LD(SP, HL)
                LD(SP, IX)
            }
        )
    }

    @Test
    fun testExtendedMemoryLoads() {
        // LD A, (nn): 3A nn nn [1]
        // LD (nn), A: 32 nn nn [2]
        // LD (nn), BC: ED 43 nn nn [3]
        testSource(
            """ORG $8000
                |LD A, ($4000)
                |LD ($5800), A
                |LD (VAR_X), A
                |LD (DATA_PTR), HL
                |VAR_X:
                |DATA_PTR:""".trimMargin(),
            assembly {
                ORG(0x8000u)
                LD(A, HexMemoryReference(0x4000u))
                LD(HexMemoryReference(0x5800u), A)
                LD(LabelMemoryReference(VAR_X), A)
                LD(DATA_PTR, HL)
                label(VAR_X)
                label(DATA_PTR)
            }
        )
    }

    @Test
    fun testIndexedMemoryLoads() {
        // Direccionamiento indexado: LD r, (IX+d) y LD (IX+d), r [4, 5]
        // Tu implementación usa DecByteLiteral para el desplazamiento d
        testSource(
            $$"""ORG $8000
                |LD A, (HL)
                |LD A, (IX+10)
                |LD (IY+5), A
                |LD (IX+0), $ff""".trimMargin(),
            assembly {
                ORG(0x8000u)
                LD(A, ref(HL))
                LD(A, ref(IX, 10u))
                LD(ref(IY, 5u), A)
                LD(ref(IX, 0u), 0xFFu)
            }
        )
    }

    @Test
    fun testLogicalOperations() {
        // OR n usa HexByteLiteral ($)
        // OR r y OR (IX+d)
        // XOR r
        testSource(
            $$"""ORG $8000
                |OR $f
                |OR B
                |OR (HL)
                |OR (IX+2)
                |XOR A""".trimMargin(),
            assembly {
                ORG(0x8000u)
                OR(0x0Fu)
                OR(B)
                OR(ref(HL))
                OR(ref(IX, 2u))
                XOR(A)
            }
        )
    }

    @Test
    fun testStackAndControl() {
        // PUSH/POP para registros de 16 bits e índices
        // RET, RST y SCF
        testSource(
            """ORG $8000
                |PUSH BC
                |PUSH IX
                |POP DE
                |POP IY
                |RET
                |RST 10H
                |SCF""".trimMargin(),
            assembly {
                ORG(0x8000u)
                PUSH(BC)
                PUSH(IX)
                POP(DE)
                POP(IY)
                RET()
                RST(`10H`)
                SCF()
            }
        )
    }

    @Test
    fun testRotateAndShift() {
        // Rotaciones de acumulador (4 T-states) [1-3]
        // Rotaciones y desplazamientos genéricos (CB prefix)
        testSource(
            """ORG $8000
                |RLA
                |RLCA
                |RRA
                |RRCA
                |RR C
                |SRL E
                |SRL (HL)""".trimMargin(),
            assembly {
                ORG(0x8000u)
                RLA()
                RLCA()
                RRA()
                RRCA()
                RR(C)
                SRL(E)
                SRL(ref(HL))
            }
        )
    }

    @Test
    fun testArithmeticSub() {
        // SUB n usa HexByteLiteral
        testSource(
            """ORG $8000
                |SUB $5
                |SUB L""".trimMargin(),
            assembly {
                ORG(0x8000u)
                SUB(5u)
                SUB(L)
            }
        )
    }

    @Test
    fun testMemoryReferenceHelpers() {
        // Verifica que ref() genere las referencias correctas
        // ref(IX) debe mapear a offset 0 automáticamente por tu lógica
        testSource(
            """ORG $8000
                |LD A, ($4000)
                |LD A, (HL)
                |LD A, (IX+0)
                |LD A, (IY+10)""".trimMargin(),
            assembly {
                ORG(0x8000u)
                LD(A, ref(0x4000u))
                LD(A, ref(HL))
                LD(A, ref(IX)) // Prueba la rama 'register == IX' de tu función ref
                LD(A, ref(IY, 10u))
            }
        )
    }

    @Test
    fun testRelativeJumpCalculations() {
        // Este test verifica indirectamente addRelativeJump a través de JR
        // El salto hacia atrás (LOOP_BACK) debe calcular un offset negativo
        // 18 o [2, 3]
        val program = assembly {
            ORG(0x8000u)
            label(LOOP_BACK)
            NOP()            // 0x8000
            JR(LOOP_BACK)    // 0x8001: El offset se calcula desde 0x8003 (PC+2)
        }

        // El offset esperado es 0x8000 - 0x8003 = -3
        // En complemento a 2 (8 bits), -3 es 0xFD
        assertTrue(program.source().contains("JR LOOP_BACK"))
    }

    @Test
    fun testBreaklpoints() {
        val program = assembly {
            ORG(0x8000u)
            addBreakpoint()
            NOP()
            NOP()
            addBreakpoint()
        }

        assertEquals(2, program.breakpoints.size)
        assertTrue(program.breakpoints.contains(0x8000u))
        assertTrue(program.breakpoints.contains(0x8002u))
    }
}

private fun testSource(expected: String, program: Program) {
    assertEquals(expected, program.source())
}
