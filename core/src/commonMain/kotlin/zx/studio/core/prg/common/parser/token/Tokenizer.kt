package zx.studio.core.prg.common.parser.token

class Tokenizer<K>(private val bnf: Bnf<K>) {

    fun tokenize(source: String): MatchResult<K>? {
        for (root in bnf.root) {
            val result = bnf.rule(root).tokenize(source, bnf)
            if (result != null && result.second.isEmpty()) {
                if (result.first.key != null) {
                    return result.first
                } else {
                    return result.first.withKey(root)
                }
            }
        }
        return null
    }
}