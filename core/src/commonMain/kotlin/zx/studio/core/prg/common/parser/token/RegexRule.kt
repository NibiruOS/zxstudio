package zx.studio.core.prg.common.parser.token

data class RegexRule<K>(
    private val pattern: String,
    override val blank: Boolean
) : BaseLeafRule<K>(blank) {
    private val regex = Regex("^($pattern).*$")

    override fun match(source: String): String? =
        regex.matchEntire(source)?.run {
            groups[1]?.value
        }
}
