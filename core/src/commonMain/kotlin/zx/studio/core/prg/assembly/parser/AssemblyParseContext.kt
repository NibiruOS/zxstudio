package zx.studio.core.prg.assembly.parser

import zx.studio.core.prg.assembly.common.BaseAssemblyBuilder
import zx.studio.core.prg.assembly.common.StringLabelRef
import zx.studio.core.prg.assembly.model.*
import zx.studio.core.prg.assembly.parser.AssemblyTokens.*
import zx.studio.core.prg.common.parser.token.MatchResult

class AssemblyParseContext(
    matches: List<MatchResult<AssemblyTokens>>
) : BaseAssemblyBuilder() {
    private val labelNames = mutableSetOf<String>()

    init {
        matches.forEach { if (it.key == LABEL) labelNames.add(it.value.trim().run { substring(0, length - 1) }) }
        matches.forEach { it.processLine() }
    }

    private fun MatchResult<AssemblyTokens>.processLine() {
        when (key) {
            EMPTY_LINE -> noOp()
            ORG -> processOrg()
            LABEL -> processLabel()
            OPERATION -> processOperation()
            DEFB -> processDefB()
            else -> throw IllegalArgumentException("Invalid line key $key and value $value")
        }
    }

    private fun noOp() {}

    private fun MatchResult<AssemblyTokens>.processOrg() {
        startBlock(child[0].asInteger())
    }

    private fun MatchResult<AssemblyTokens>.processLabel() {
        val labelName = child.first().value
        addLabel(StringLabelRef(labelName), Label(labelName, currentAddress()))
    }

    private fun MatchResult<AssemblyTokens>.processOperation() {
        val opCodeName = child[0].value
        val opCode = OpCode.entries.find { it.name == opCodeName }
            ?: throw IllegalArgumentException("Opcode not found: $opCodeName")

        if (child[1].key == OPERATION_ARGUMENTS) {
            val args = child[1].value.split(",").map {
                it.trim()
            }
            val operationKeyArgs = args.map {
                if (it.startsWith("$") || it.toIntOrNull() != null || labelNames.contains(it)) {
                    "_"
                } else {
                    it
                }
            }
            opCode.addOp(*operationKeyArgs.toTypedArray()) {
                args.mapNotNull {
                    when {
                        it.startsWith("$") || it.toIntOrNull() != null -> it.parseInteger()
                        labelNames.contains(it) -> buildLabelRef(StringLabelRef(it))
                        else -> null
                    }
                }
            }
        } else {
            opCode.addOp()
        }
    }

    private fun MatchResult<AssemblyTokens>.processDefB() {
        child[0].apply {
            when (key) {
                STRING -> addLine(StringDefB(value.trim().run { substring(1, length - 1) }))
                INTEGER_LIST -> addLine(DefB(value.split(",").map { it.parseInteger() }))
                else -> throw IllegalArgumentException("Invalid defb child key $this")
            }
        }
    }

    private fun MatchResult<AssemblyTokens>.asInteger() = when (key) {
        DEC_INTEGER_LITERAL -> value.toInt().toUShort()
        HEX_INTEGER_LITERAL -> value.substring(1).toInt(16).toUShort()
        else -> throw IllegalArgumentException("Invalid integer with key $key and value $value")
    }
}

private fun String.parseInteger() = trim().run {
    val isHex = startsWith("$")
    val value = if (isHex) {
        substring(1).toUShort(16)
    } else {
        toUShort()
    }
    val isByte = value < 256u
    if (isHex) {
        if (isByte) {
            HexByteLiteral(value.toUByte())
        } else {
            HexWordLiteral(value)
        }
    } else {
        if (isByte) {
            DecByteLiteral(value.toUByte())
        } else {
            DecWordLiteral(value)
        }
    }
}

