package zx.studio.core.prg.common.parser.token

class RefRule<K>(
    val reference: K,
    override val blank: Boolean
) : Rule<K> {
    override fun tokenize(source: String, bnf: Bnf<K>) =
        bnf.rule(reference).tokenize(source, bnf)?.run {
            if (first.key != null) {
                this
            } else {
                Pair(first.withKey(reference), second)
            }
        }
}