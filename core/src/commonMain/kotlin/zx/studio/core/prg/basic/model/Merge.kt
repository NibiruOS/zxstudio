package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.MERGE

data class Merge(private val filename: StringExpression) : Statement {
    override fun source() = "${MERGE.text} ${filename.source()}"
    override fun binary() = listOf(MERGE.value)
}