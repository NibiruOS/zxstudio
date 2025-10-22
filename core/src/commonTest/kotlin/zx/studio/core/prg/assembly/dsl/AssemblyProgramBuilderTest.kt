package zx.studio.core.prg.assembly.dsl

import zx.studio.core.prg.assembly.dsl.AssemblyProgramBuilderTest.Labels.*
import zx.studio.core.prg.assembly.dsl.RegisterToken.*
import zx.studio.core.prg.assembly.dsl.RstToken.`10H`
import zx.studio.core.prg.common.model.Program
import kotlin.test.Test
import kotlin.test.assertEquals

class AssemblyProgramBuilderTest {
    enum class Labels { MY_LOOP, END_PROGRAM, MY_STRING }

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
            assembly<Labels> {
                ORG(0x8000)
                LD(BC, MY_LOOP)
                label(MY_LOOP)
                LD(A, `(BC)`)
                CP(0)
                JR(Z, END_PROGRAM)
                RST(`10H`)
                INC(BC)
                JR(MY_LOOP)
                label(END_PROGRAM)
                RET()
                label(MY_STRING)
                DEFB("Hello, world!")
                DEFB(13, 0)
            })
    }
}

private fun testSource(expected: String, program: Program) {
    assertEquals(expected, program.source())
}
