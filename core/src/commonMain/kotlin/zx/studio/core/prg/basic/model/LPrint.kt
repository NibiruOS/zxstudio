package zx.studio.core.prg.basic.model

import zx.studio.core.memory.Token.LPRINT
import zx.studio.core.prg.common.model.CodeElement
import kotlin.collections.List
import kotlin.collections.toTypedArray

data class LPrint(private val parameters: List<CodeElement>) :
    BaseSemicolonStatement(LPRINT, *parameters.toTypedArray())