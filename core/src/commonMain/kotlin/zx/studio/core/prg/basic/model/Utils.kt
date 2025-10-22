package zx.studio.core.prg.basic.model

inline fun <reified T> T?.asArray(): Array<T> = (this?.run { arrayOf(this) } ?: arrayOf())
