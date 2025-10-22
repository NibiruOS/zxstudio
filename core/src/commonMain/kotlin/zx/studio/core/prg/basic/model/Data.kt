package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.DATA
import kotlin.collections.List
import kotlin.collections.toTypedArray

data class Data(private val parameters: List<Expression>) : BaseStatement(DATA, *(parameters.toTypedArray()))