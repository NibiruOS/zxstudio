package zx.studio.core.prg.common.parser.token

class EqRule<K>(
    private val value: String,
    override val blank: Boolean
) : BaseLeafRule<K>(blank) {
    override fun match(source: String) = if (source.startsWith(value)) value else null
}