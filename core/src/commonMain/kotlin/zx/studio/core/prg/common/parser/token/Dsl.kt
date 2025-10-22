package zx.studio.core.prg.common.parser.token

fun <K> bnf(
    initializer: BnfBuilder<K>.() -> Unit
): Bnf<K> {
    return BnfBuilder<K>().apply(initializer).build()
}
