package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.FN
import kotlin.collections.List
import kotlin.collections.joinToString

data class Fn(
    private val name: String,
    private val parameters: List<String>,
) : Statement {
    override fun source() = "${FN.text} ${name}(${parameters.joinToString(",")})"
    override fun binary() = listOf(FN.value)
}