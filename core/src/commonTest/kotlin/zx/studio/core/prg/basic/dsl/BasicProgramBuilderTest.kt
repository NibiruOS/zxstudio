package zx.studio.core.prg.basic.dsl

import zx.studio.core.memory.Color.BLUE
import zx.studio.core.memory.Color.RED
import zx.studio.core.prg.common.model.Program
import kotlin.test.Test
import kotlin.test.assertEquals

class BasicProgramBuilderTest {
    @Test
    fun printStringLiteral() {
        testSource(
            """10 PRINT "Hola mundo"""",
            sinclairBasic {
                10 PRINT "Hola mundo"
            })
    }

    @Test
    fun printIntegerLiteral() {
        testSource(
            "10 PRINT 123",
            sinclairBasic {
                10 PRINT 123
            })
    }

    @Test
    fun printFloatLiteral() {
        testSource(
            "10 PRINT 123.456",
            sinclairBasic {
                10 PRINT 123.456
            })
    }

    @Test
    fun printStringVariable() {
        testSource(
            "10 PRINT A$",
            sinclairBasic {
                10 PRINT vs("a")
            })
    }

    @Test
    fun printNumericVariable() {
        testSource(
            "10 PRINT A",
            sinclairBasic {
                10 PRINT v("a")
            })
    }

    @Test
    fun goToIntegerLiteral() {
        testSource(
            "10 GO TO 123",
            sinclairBasic {
                10 GOTO 123
            })
    }

    @Test
    fun goToFloatLiteral() {
        testSource(
            "10 GO TO 123.456",
            sinclairBasic {
                10 GOTO 123.456
            })
    }

    @Test
    fun goToNumericVariable() {
        testSource(
            "10 GO TO ABC",
            sinclairBasic {
                10 GOTO v("abc")
            })
    }

    @Test
    fun borderEnum() {
        testSource(
            "10 BORDER 1",
            sinclairBasic {
                10 BORDER BLUE
            })
    }

    @Test
    fun letWithStringLiteral() {
        testSource(
            """10 LET A$ = "Hola mundo"""",
            sinclairBasic {
                10 LET v("A") `=` "Hola mundo"  // Variable type inference!!!!
            })
    }

    @Test
    fun letWithIntegerLiteral() {
        testSource(
            "10 LET A = 123",
            sinclairBasic {
                10 LET v("A") `=` 123  // Variable type inference!!!!
            })
    }


    @Test
    fun letWithFloatLiteral() {
        testSource(
            "10 LET A = 123.456",
            sinclairBasic {
                10 LET v("A") `=` 123.456  // Variable type inference!!!!
            })
    }

    @Test
    fun usr() {
        testSource(
            "10 PRINT USR 32768",
            sinclairBasic {
                10 PRINT USR(0x8000)
            })
    }

    @Test
    fun lineSorting() {
        testSource(
            """10 PRINT "Primera linea"
                |20 PRINT "Segunda linea"""".trimMargin(),
            sinclairBasic {
                20 PRINT "Segunda linea"
                10 PRINT "Primera linea"
            })
    }

    @Test
    fun renum() {
        testSource(
            """10 PRINT "Hola"
                |20 PRINT "que tal?"
                |30 LET A$ = "hola"
                |40 LET B = 11
                |50 LET C = 123.456
                |60 PRINT A$
                |70 PRINT B
                |80 PRINT C
                |90 BORDER 2
                |100 BORDER 1
                |110 GO TO 40""".trimMargin(),
            sinclairBasic {
                10 PRINT "Hola"
                15 PRINT "que tal?"
                17 LET v("A") `=` "hola"
                18 LET v("b") `=` 11
                19 LET v("c") `=` 123.456
                20 PRINT vs("a")
                21 PRINT v("b")
                22 PRINT v("c")
                35 BORDER BLUE
                30 BORDER RED
                39 GOTO 18
            }.renum()
        )
    }
}

private fun testSource(expected: String, program: Program) {
    assertEquals(expected, program.source())
}
