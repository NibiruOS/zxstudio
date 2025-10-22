package zx.studio.core.prg.basic.model

class NumericVariable(val name: String) : Variable(name), NumericExpression {
    override fun source() = normalizedName()
}