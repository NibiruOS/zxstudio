package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.DIM
import kotlin.String
import kotlin.collections.List
import kotlin.collections.joinToString
import kotlin.collections.map

data class Dim(
    private val variable: String,
    private val dimensions: List<NumericExpression>
) : Statement {
    override fun source() = "${DIM.text} $variable(${dimensions.map { it.source() }.joinToString(",")})"
    override fun binary() = listOf(DIM.value)
}