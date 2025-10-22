package zx.studio.core.prg.common.parser.token

abstract class BaseLeafRule<K>(override val blank: Boolean) : Rule<K> {
    abstract fun match(source: String): String?
    override fun tokenize(source: String, bnf: Bnf<K>): Pair<MatchResult<K>, String>? {
        return match(source)?.let {
            Pair(MatchResult(null, it, listOf()), source.substring(it.length))
        }
    }
}