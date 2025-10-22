package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token
import zx.studio.core.memory.toUBytes
import zx.studio.core.prg.common.model.CodeElement
import kotlin.collections.List

// TODO: Una línea puede tener varias sentencias, separadas por :
data class CodeLine(
    val number: UShort,
    val statement: Statement
) : CodeElement {
    override fun source() = "$number ${statement.source()}"
    override fun binary(): List<UByte> {
        val sentenceBinary = statement.binary()
        return number.toUBytes().reversed() +
                listOf((sentenceBinary.size + 1).toUShort()).toUBytes() +
                sentenceBinary +
                listOf(Token.ENTER.value)
    }
}