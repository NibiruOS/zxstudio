package zx.studio.core.prg.common.parser.token

sealed interface Rule<K> {
    val blank: Boolean
    fun tokenize(source: String, bnf: Bnf<K>): Pair<MatchResult<K>, String>?
}
