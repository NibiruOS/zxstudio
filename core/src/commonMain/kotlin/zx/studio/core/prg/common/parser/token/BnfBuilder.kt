package zx.studio.core.prg.common.parser.token

import zx.studio.core.memory.Token

class BnfBuilder<K> {
    private val rules = mutableMapOf<K, Rule<K>>()
    fun K.ref(blank: Boolean = false) = RefRule(this, blank)

    fun String.eq(blank: Boolean = true) = EqRule<K>(this, blank)
    fun Token.eq(blank: Boolean = true) = text.eq(blank)

    infix fun K.eq(value: String) = apply { rules[this] = value.eq() }
    infix fun K.eq(token: Token) = eq(token.text)

    fun String.regex(blank: Boolean = false) = RegexRule<K>(this, blank)
    fun Token.regex(blank: Boolean = false) = text.regex(blank)

    infix fun K.regex(pattern: String) = apply { rules[this] = pattern.regex() }
    infix fun K.regex(token: Token) = regex(token.text)

    infix fun K.seq(items: List<Rule<K>>) = apply { rules[this] = SeqRule(items, true) }
    infix fun K.seq(item: Rule<K>) = seq(listOf(item))

    infix fun K.alt(items: List<Rule<K>>) = apply { rules[this] = AltRule(items, true) }

    fun build(): Bnf<K> {
        val bnf = Bnf(rules)
        val notFound = bnf.references.filter { !rules.contains(it) }

        if (notFound.isNotEmpty()) {
            throw IllegalStateException("Rules not found: $notFound")
        }

        return bnf
    }
}