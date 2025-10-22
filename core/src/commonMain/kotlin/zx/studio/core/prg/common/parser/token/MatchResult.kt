package zx.studio.core.prg.common.parser.token

data class MatchResult<K>(
    val key: K?,
    val value: String,
    val child: List<MatchResult<K>>
) {
    fun withKey(newKey: K) = MatchResult(newKey, value, child)
}
