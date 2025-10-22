package zx.studio.core.prg.basic.parser

import kotlin.test.Test
import kotlin.test.assertEquals

class BasicProgramParserTest {
    @Test
    fun printStringLiteral() {
        testSource("""10 PRINT "Hola mundo"""")
    }

    @Test
    fun printIntegerLiteral() {
        testSource("10 PRINT 123")
    }

    @Test
    fun printFloatLiteral() {
        testSource("10 PRINT 123.456")
    }

    @Test
    fun printStringVariable() {
        testSource("10 PRINT A$")
    }

    @Test
    fun printNumericVariable() {
        testSource("10 PRINT A")
    }

    @Test
    fun goToIntegerLiteral() {
        testSource("10 GO TO 123")
    }

    @Test
    fun goToFloatLiteral() {
        testSource("10 GO TO 123.456")
    }

    @Test
    fun goToNumericVariable() {
        testSource("10 GO TO ABC")
    }

    @Test
    fun borderIntegerLiteral() {
        testSource("10 BORDER 1")
    }

    @Test
    fun borderFloatLiteral() {
        testSource("10 BORDER 1.2")
    }

    @Test
    fun letWithStringLiteral() {
        testSource("""10 LET A$ = "Hola mundo"""")
    }

    @Test
    fun letWithIntegerLiteral() {
        testSource("10 LET A = 123")
    }

    @Test
    fun letWithFloatLiteral() {
        testSource("10 LET A = 123.456")
    }

    @Test
    fun usr() {
        testSource("10 PRINT USR 32768")
    }

    @Test
    fun lineSorting() {
        testSource(
            """10 PRINT "Primera linea"
                |20 PRINT "Segunda linea"""".trimMargin(),
            """20 PRINT "Segunda linea"
                |10 PRINT "Primera linea"""".trimMargin()
        )
    }

    @Test
    fun renum() {
        assertEquals(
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
            BasicProgramParser().parse(
                """
                |10 PRINT "Hola"
                |15 PRINT "que tal?"
                |17 LET a$ = "hola"
                |18 LET b = 11
                |19 LET c = 123.456
                |20 PRINT a$
                |21 PRINT b
                |22 PRINT c
                |35 BORDER 1
                |30 BORDER 2
                39 GO TO 18""".trimMargin()
            ).renum().source()
        )
    }
}

private fun testSource(source: String) {
    testSource(source, source)
}

private fun testSource(expectedSource: String, source: String) {
    val program = BasicProgramParser().parse(source)
    assertEquals(expectedSource, program.source())
}
