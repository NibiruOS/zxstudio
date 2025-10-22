package zx.studio.core.prg.basic.model

import zx.studio.core.memory.toAscii

abstract class Variable(private val name: String) : Expression {
    override fun binary() = source().toAscii()
    protected fun normalizedName() = name.uppercase()
}