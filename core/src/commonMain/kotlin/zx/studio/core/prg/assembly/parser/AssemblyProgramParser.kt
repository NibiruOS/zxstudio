package zx.studio.core.prg.assembly.parser

import zx.studio.core.prg.assembly.model.AssemblyProgram
import zx.studio.core.prg.assembly.parser.AssemblyTokens.*
import zx.studio.core.prg.common.parser.ProgramParser
import zx.studio.core.prg.common.parser.token.Tokenizer
import zx.studio.core.prg.common.parser.token.bnf

class AssemblyProgramParser : ProgramParser<AssemblyProgram> {
    private val tokenizer = bnf {
        DEC_INTEGER_LITERAL regex "[0-9]+"
        HEX_INTEGER_LITERAL regex "\\$[0-9]+"
        INTEGER_LITERAL alt listOf(DEC_INTEGER_LITERAL.ref(), HEX_INTEGER_LITERAL.ref())
        OPCODE regex "[A-Za-z]+"
        SPACE regex "\\s*"

        ORG seq listOf(
            "ORG".eq(),
            SPACE.ref(true),
            INTEGER_LITERAL.ref()
        )

        val argRegex = "[a-zA-Z0-9\\$\\(\\)_]+"
        OPERATION_ARGUMENTS regex "$argRegex(\\s*,\\s*$argRegex)*"
        MAYBE_OPERATION_ARGUMENTS alt listOf(OPERATION_ARGUMENTS.ref(), SPACE.ref())
        OPERATION seq listOf(
            OPCODE.ref(),
            SPACE.ref(true),
            MAYBE_OPERATION_ARGUMENTS.ref()
        )

        LABEL_NAME regex "[a-zA-Z_]+"
        LABEL seq listOf(
            LABEL_NAME.ref(),
            SPACE.ref(true),
            ":".eq(),
        )

        val intRegex = "\\$?[0-9\\(\\)_]+"
        STRING regex "\".*\""
        INTEGER_LIST regex "$intRegex(\\s*,\\s*$intRegex)*"
        DEFB_ARGS alt listOf(STRING.ref(), INTEGER_LIST.ref())
        DEFB seq listOf(
            "DEFB".eq(),
            SPACE.ref(true),
            DEFB_ARGS.ref()
        )

        LINE alt listOf(
            ORG.ref(),
            LABEL.ref(),
            DEFB.ref(),
            OPERATION.ref(), // Operation tiene que ser ultimo porque puede coincidir con otros, como DEFB
        )

        EMPTY_LINE seq SPACE.ref(true)
    }.let {
        Tokenizer(it)
    }

    override fun parse(source: String) = AssemblyParseContext(
        source.split("\n")
            .withIndex()
            .map {
                tokenizer.tokenize(it.value.trim())
                    ?: throw IllegalArgumentException("Invalid syntax at line ${it.index}: ${it.value}")
            }).build()

}
