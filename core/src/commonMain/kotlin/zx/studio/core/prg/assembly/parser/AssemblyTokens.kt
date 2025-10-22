package zx.studio.core.prg.assembly.parser

enum class AssemblyTokens {
    DEC_INTEGER_LITERAL,
    HEX_INTEGER_LITERAL,
    INTEGER_LITERAL,

    ORG,
    LABEL_NAME,
    LABEL,

    OPCODE,
    OPERATION_ARGUMENTS,
    MAYBE_OPERATION_ARGUMENTS,
    OPERATION,

    STRING,
    INTEGER_LIST,
    DEFB_ARGS,
    DEFB,

    SPACE,

    LINE,
    EMPTY_LINE
}