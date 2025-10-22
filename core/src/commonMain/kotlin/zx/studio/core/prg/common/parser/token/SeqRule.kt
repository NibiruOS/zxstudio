package zx.studio.core.prg.common.parser.token

data class SeqRule<K>(
    val sequence: List<Rule<K>>,
    override val blank: Boolean = false
) : Rule<K> {
    override fun tokenize(source: String, bnf: Bnf<K>): Pair<MatchResult<K>, String>? {
        var value = ""
        var remaining = source
        val children = mutableListOf<MatchResult<K>>()
        for (seqRule in sequence) {
            val child = seqRule.tokenize(remaining, bnf)
            if (child != null) {
                val childMatch = child.first
                value += childMatch.value
                remaining = remaining.substring(childMatch.value.length)
                if (!seqRule.blank) {
                    children.add(childMatch)
                }
            } else {
                return null
            }
        }
        return Pair(MatchResult(null, value, children), remaining)
    }
}