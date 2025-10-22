package zx.studio.core.prg.basic.parser

import zx.studio.core.memory.Token.BORDER
import zx.studio.core.memory.Token.GO_TO
import zx.studio.core.memory.Token.LET
import zx.studio.core.memory.Token.PRINT
import zx.studio.core.memory.Token.USR
import zx.studio.core.prg.basic.model.*
import zx.studio.core.prg.basic.parser.BasicTokens.*
import zx.studio.core.prg.common.parser.ProgramParser
import zx.studio.core.prg.common.parser.token.MatchResult
import zx.studio.core.prg.common.parser.token.Tokenizer
import zx.studio.core.prg.common.parser.token.bnf

class BasicProgramParser : ProgramParser<BasicProgram> {
    // TODO: el tema de los blank se debería poder definir a nivel general, asi no es tan verborrágico
    private val tokenizer = bnf {
        INTEGER_LITERAL regex "[0-9]+"
        FLOAT_LITERAL regex "[0-9]+\\.[0-9]+"
        STRING_LITERAL regex "\".*\""
        STRING_VARIABLE regex "[a-zA-Z]\\$"
        NUMERIC_VARIABLE regex "[a-zA-Z]\\w*"
        ARRAY_VARIABLE regex "[a-zA-Z]"
        EQUALS regex "="
        SPACE regex "\\s*"

        NUMBER_LITERAL alt listOf(INTEGER_LITERAL.ref(), FLOAT_LITERAL.ref())
        ANY_LITERAL alt listOf(NUMBER_LITERAL.ref(), STRING_LITERAL.ref())
        ANY_VARIABLE alt listOf(STRING_VARIABLE.ref(), NUMERIC_VARIABLE.ref(), ARRAY_VARIABLE.ref())

        STRING_EXPRESSION alt listOf(STRING_LITERAL.ref(), STRING_VARIABLE.ref())
        NUMERIC_EXPRESSION alt listOf(NUMBER_LITERAL.ref(), NUMERIC_VARIABLE.ref(), USR_EXPRESSION.ref())
        EXPRESSION alt listOf(STRING_EXPRESSION.ref(), NUMERIC_EXPRESSION.ref())

        USR_EXPRESSION seq listOf(
            USR.eq(),
            SPACE.ref(true),
            NUMERIC_EXPRESSION.ref()
        )

        PRINT_SENTENCE seq listOf(
            PRINT.eq(),
            SPACE.ref(true),
            EXPRESSION.ref()
        )

        GOTO_SENTENCE seq listOf(
            GO_TO.eq(),
            SPACE.ref(true),
            NUMERIC_EXPRESSION.ref()
        )

        BORDER_SENTENCE seq listOf(
            BORDER.eq(),
            SPACE.ref(true),
            NUMBER_LITERAL.ref()
        )

        LET_SENTENCE seq listOf(
            LET.eq(),
            SPACE.ref(true),
            ANY_VARIABLE.ref(),
            SPACE.ref(true),
            EQUALS.ref(),
            SPACE.ref(true),
            ANY_LITERAL.ref()
        )

        SENTENCE alt listOf(
            PRINT_SENTENCE.ref(),
            GOTO_SENTENCE.ref(),
            BORDER_SENTENCE.ref(),
            LET_SENTENCE.ref()
        )

        LINE seq listOf(
            SPACE.ref(true),
            INTEGER_LITERAL.ref(),
            SPACE.ref(true),
            SENTENCE.ref(),
            SPACE.ref(true)
        )

        EMPTY_LINE seq SPACE.ref(true)
    }.let {
        Tokenizer(it)
    }

    override fun parse(source: String) =
        BasicProgram(
            source.split("\n")
                .withIndex()
                .map {
                    tokenizer.tokenize(it.value)
                        ?: throw IllegalArgumentException("Invalid syntax at line ${it.index}: ${it.value}")
                }
                .mapNotNull { it.asLine() }
        )
}

private fun MatchResult<BasicTokens>.asUShort() = value.toUShort()

private fun MatchResult<BasicTokens>.asFloat() = value.toFloat()

private fun MatchResult<BasicTokens>.fromStringLiteral() = value.substring(1, value.length - 1)

private fun MatchResult<BasicTokens>.fromStringVariableName() = value.replace("$", "")

private fun MatchResult<BasicTokens>.asLine() = when (key) {
    EMPTY_LINE -> null
    LINE -> CodeLine(child[0].asUShort(), child[1].asSentence())
    else -> throw IllegalArgumentException("Invalid line key $key and value $value")
}

private fun MatchResult<BasicTokens>.asSentence() = when (key) {
    PRINT_SENTENCE -> Print(child[0].asExpression())
    GOTO_SENTENCE -> Goto((child[0].asNumericExpression()))
    BORDER_SENTENCE -> Border((child[0].asNumericExpression()))
    LET_SENTENCE -> asLet()
    else -> throw IllegalArgumentException("Invalid sentence key $key and value $value")
}

private fun MatchResult<BasicTokens>.asExpression() = when (key) {
    STRING_LITERAL, STRING_VARIABLE -> asStringExpression()
    INTEGER_LITERAL, FLOAT_LITERAL, NUMERIC_VARIABLE -> asNumericExpression()
    USR_EXPRESSION -> asNumericExpression()
    else -> throw IllegalArgumentException("Invalid expression key $key and value $value")
}

private fun MatchResult<BasicTokens>.asStringExpression(): StringExpression = when (key) {
    STRING_LITERAL -> StringLiteral(fromStringLiteral())
    STRING_VARIABLE -> StringVariable(fromStringVariableName())
    else -> throw IllegalArgumentException("Invalid string expression key $key and value $value")
}

private fun MatchResult<BasicTokens>.asNumericExpression(): NumericExpression = when (key) {
    INTEGER_LITERAL -> IntegerLiteral(asUShort())
    FLOAT_LITERAL -> FloatLiteral(asFloat())
    NUMERIC_VARIABLE -> NumericVariable(value)
    USR_EXPRESSION -> Usr(child[0].asNumericExpression())
    else -> throw IllegalArgumentException("Invalid numeric expression key $key and value $value")
}

private fun MatchResult<BasicTokens>.asLet() = Pair(child[0], child[2]).let { (variable, value) ->
    when (Pair(variable.key, value.key)) {
        Pair(STRING_VARIABLE, STRING_LITERAL) -> Let(
            StringVariable(variable.fromStringVariableName()),
            StringLiteral(value.fromStringLiteral())
        )

        Pair(NUMERIC_VARIABLE, INTEGER_LITERAL) -> Let(
            NumericVariable(variable.value),
            IntegerLiteral(value.asUShort())
        )

        Pair(NUMERIC_VARIABLE, FLOAT_LITERAL) -> Let(
            NumericVariable(variable.value),
            FloatLiteral(value.asFloat())
        )

        else -> throw IllegalArgumentException("Invalid let with variable $variable and value $value")
    }
}
