package zx.studio.core.prg.basic.model

data class StringVariable(val name: String) : Variable(name), StringExpression {
    override fun source() = "${normalizedName()}$"
}