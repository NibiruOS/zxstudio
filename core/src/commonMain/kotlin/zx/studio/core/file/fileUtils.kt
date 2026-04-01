package zx.studio.core.file

import zx.studio.core.memory.toUShort

fun List<UByte>.uShort(pos: Int) = toUShort(this[pos], this[pos + 1])
