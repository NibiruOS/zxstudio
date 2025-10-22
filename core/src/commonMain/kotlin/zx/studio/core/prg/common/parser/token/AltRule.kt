package zx.studio.core.prg.common.parser.token

data class AltRule<K>(
    val options: List<Rule<K>>,
    override val blank: Boolean = false
) : Rule<K> {
    override fun tokenize(source: String, bnf: Bnf<K>): Pair<MatchResult<K>, String>? {
        // Busco primero un match exacto, si no lo encuentro, busco uno que permita tokens sobrantes
        for (remainingTokensValidation in listOf<(String) -> Boolean>({ it.isEmpty() }, { true })) {
            for (altRule in options) {
                val childMatch = altRule.tokenize(source, bnf)
                if (childMatch != null && remainingTokensValidation(childMatch.second)) {
                    return childMatch
                }
            }
        }
        return null
    }
}