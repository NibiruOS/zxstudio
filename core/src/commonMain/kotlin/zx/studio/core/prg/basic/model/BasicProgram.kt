package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Snapshot
import zx.studio.core.memory.SystemVariable.*
import zx.studio.core.memory.Token.*
import zx.studio.core.prg.common.model.Program
import kotlin.IllegalArgumentException
import kotlin.Pair
import kotlin.apply
import kotlin.collections.List
import kotlin.collections.firstOrNull
import kotlin.collections.flatMap
import kotlin.collections.joinToString
import kotlin.collections.map
import kotlin.collections.mapIndexed
import kotlin.collections.plus
import kotlin.collections.sortedBy
import kotlin.collections.toMap
import kotlin.math.roundToInt
import kotlin.run
import kotlin.toUShort

data class BasicProgram(val lines: List<CodeLine>) : Program {
    private val sortedLines = lines.sortedBy { it.number }
    override fun source() = sortedLines.joinToString("\n") { it.source() }
    override fun binary() = sortedLines.flatMap { it.binary() } +
            listOf(BLANK.value)

    override fun writeTo(snapshot: Snapshot) {
        snapshot.memory.apply {
            // Código basic
            val codeBinary = binary()
            val prog = readS(PROG)
            update(prog, codeBinary)

            // Tabla de variables
            val vars = (prog + codeBinary.size.toUShort()).toUShort()
            updateS(VARS, vars)
            updateB(vars, VARS_END_MARKER.value)

            // Línea en edición
            val eLine = (vars + 1u).toUShort()
            updateS(E_LINE, eLine)
            updateB(eLine, ENTER.value)

            // Stack y otras variables del sistema
            val stkEnd = (eLine + 2u).toUShort()
            updateS(STKEND, stkEnd)
            updateS(WORKSP, stkEnd)
            updateS(STKBOT, stkEnd)
        }
    }

    fun renum(): BasicProgram {
        val oldToNewNumber = sortedLines.mapIndexed { index, line -> Pair(line.number, ((index + 1) * 10).toUShort()) }
            .toMap()
        return BasicProgram(sortedLines.map { line ->
            val newLine = oldToNewNumber[line.number]!!
            if (line.statement is Goto) {
                val roundedLine = when (line.statement.lineNumber) {
                    is IntegerLiteral -> line.statement.lineNumber.value.toUShort()
                    is FloatLiteral -> line.statement.lineNumber.value.roundToInt().toUShort()
                    else -> throw IllegalArgumentException("GO TO with no literal at $line")
                }

                val targetLine = sortedLines.firstOrNull { it.number >= roundedLine }
                    ?.run { oldToNewNumber[number] }

                if (targetLine != null) {
                    CodeLine(newLine, Goto(IntegerLiteral(targetLine)))
                } else {
                    throw IllegalArgumentException("Line ${line.statement.lineNumber} not found ar $line")
                }
            } else {
                CodeLine(newLine, line.statement)
            }
        })
    }
}