package zx.studio.core.prg.assembly.parser

import kotlin.test.Test
import kotlin.test.assertEquals

class AssemblyProgramParserTest {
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
                |DEFB 13, 0""".trimMargin()
        )
    }
}

private fun testSource(source: String) {
    testSource(source, source)
}

private fun testSource(expectedSource: String, source: String) {
    val program = AssemblyProgramParser().parse(source)
    assertEquals(expectedSource, program.source())
}