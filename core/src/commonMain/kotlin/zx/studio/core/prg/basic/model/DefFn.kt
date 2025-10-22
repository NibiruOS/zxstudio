package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.DEF_FN
import kotlin.collections.List
import kotlin.collections.joinToString

data class DefFn(
    private val name: String,
    private val parameters: List<String>,
    private val body: Expression
) : Statement {
    override fun source() = "${DEF_FN.text} ${name}(${parameters.joinToString(",")}) = ${body.source()}"
    override fun binary() = listOf(DEF_FN.value)
}