package zx.studio.core.prg.basic.dsl

import zx.studio.core.memory.Color
import zx.studio.core.prg.basic.model.*
import kotlin.Int
import kotlin.text.uppercase
import kotlin.toUShort

class BasicProgramBuilder {
    private val lines = mutableListOf<CodeLine>()
    infix fun Number.PRINT(data: String) = addLine(Print(StringLiteral(data)))
    infix fun Number.PRINT(data: UShort) = addLine(Print(IntegerLiteral(data)))
    infix fun Number.PRINT(data: Int) = PRINT(data.toUShort())
    infix fun Number.PRINT(data: Float) = addLine(Print(FloatLiteral(data)))
    infix fun Number.PRINT(data: Double) = PRINT(data.toFloat())
    infix fun Number.PRINT(variable: NumericVariableName) = addLine(Print(NumericVariable(variable.variable)))
    infix fun Number.PRINT(variable: StringVariableName) = addLine(Print(StringVariable(variable.variable)))
    infix fun Number.PRINT(expression: Expression) = addLine(Print(expression))
    infix fun Number.GOTO(lineNumber: UShort) = addLine(Goto(IntegerLiteral(lineNumber)))
    infix fun Number.GOTO(lineNumber: Int) = GOTO(lineNumber.toUShort())
    infix fun Number.GOTO(lineNumber: Float) = addLine(Goto(FloatLiteral(lineNumber)))
    infix fun Number.GOTO(lineNumber: Double) = GOTO(lineNumber.toFloat())
    infix fun Number.GOTO(variable: NumericVariableName) = addLine(Goto(NumericVariable(variable.variable)))
    infix fun Number.BORDER(color: Color) = addLine(Border(IntegerLiteral(color.value.toUShort())))
    infix fun Number.RANDOMIZE(expression: Expression) = addLine(Randomize(expression))

    infix fun Number.LET(variable: VariableName) = LetBuilder(this, variable)

    fun USR(address: UShort) = Usr(IntegerLiteral(address))
    fun USR(address: Int) = USR(address.toUShort())

    infix fun v(variable: String) = NumericVariableName(variable)
    infix fun vs(variable: String) = StringVariableName(variable)

    fun build(): BasicProgram = BasicProgram(lines)

    private fun Number.addLine(statement: Statement) {
        lines.add(CodeLine(this.toInt().toUShort(), statement))
    }

    inner class LetBuilder(private val line: Number, private val variableName: VariableName) {
        infix fun `=`(value: String) = line.addLine(Let(StringVariable(variableName.variable), StringLiteral(value)))
        infix fun `=`(value: UShort) = line.addLine(Let(NumericVariable(variableName.variable), IntegerLiteral(value)))
        infix fun `=`(value: Int) = this `=` value.toUShort()
        infix fun `=`(value: Float) = line.addLine(Let(NumericVariable(variableName.variable), FloatLiteral(value)))
        infix fun `=`(value: Double) = this `=` value.toFloat()
    }

    abstract class VariableName(val variable: String) {
        abstract fun name(): String
    }

    data class StringVariableName(val varName: String) : VariableName(varName) {
        override fun name() = variable.uppercase()
    }

    data class NumericVariableName(val varName: String) : VariableName(varName) {
        override fun name() = "${variable.uppercase()}$"
    }
}

