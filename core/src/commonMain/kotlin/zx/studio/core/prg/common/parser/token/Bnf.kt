package zx.studio.core.prg.common.parser.token

class Bnf<K>(private val rules: Map<K, Rule<K>>) {
    fun rule(rule: K): Rule<K> = rules.getValue(rule)

    val references: Set<K> = rules.values.references()

    val root: Set<K> = rules.keys - references

    private fun Collection<Rule<K>>.references(): Set<K> = flatMap {
        it.references()
    }.toSet()

    private fun Rule<K>.references(): Set<K> {
        return when (this) {
            is BaseLeafRule -> setOf()
            is RefRule -> setOf(reference)
            is SeqRule<K> -> sequence.references()
            is AltRule<K> -> options.references()
        }
    }
}